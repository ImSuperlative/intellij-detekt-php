package com.github.imsuperlative.intellijdetektphp.config

import com.intellij.openapi.vfs.LocalFileSystem
import com.intellij.openapi.vfs.VirtualFile
import com.intellij.testFramework.fixtures.BasePlatformTestCase
import java.io.File

class DetektPhpConfigTest : BasePlatformTestCase() {
    private lateinit var config: DetektPhpConfig

    override fun setUp() {
        super.setUp()
        config = DetektPhpConfig.getInstance(project)
    }

    override fun tearDown() {
        try {
            val basePath = project.basePath
            if (basePath != null) {
                File(basePath, "detekt-php.json").delete()
            }
        } finally {
            super.tearDown()
        }
    }

    fun testGetInspectionConfigReturnsNullWhenNoConfigFile() {
        assertNull(config.getInspectionConfig("PhpCyclomaticComplexity"))
    }

    fun testGetInspectionConfigReturnsMatchingBlock() {
        writeConfig(
            """
            {
                "CyclomaticComplexity": {
                    "threshold": 5
                }
            }
            """,
        )

        val result = config.getInspectionConfig("PhpCyclomaticComplexity")

        assertNotNull(result)
        assertEquals(5, result!!.get("threshold").asInt)
    }

    fun testGetInspectionConfigStripsPhpPrefix() {
        writeConfig(
            """
            {
                "MethodTooLong": {
                    "threshold": 100
                }
            }
            """,
        )

        // "PhpMethodTooLong" -> strips "Php" -> looks up "MethodTooLong"
        val result = config.getInspectionConfig("PhpMethodTooLong")
        assertNotNull(result)
        assertEquals(100, result!!.get("threshold").asInt)
    }

    fun testGetInspectionConfigReturnsNullForMissingKey() {
        writeConfig("""{"CyclomaticComplexity": {"threshold": 5}}""")

        assertNull(config.getInspectionConfig("PhpMethodTooLong"))
    }

    fun testIsInspectionActiveReturnsTrueWhenNoConfigFile() {
        assertTrue(config.isInspectionActive("PhpCyclomaticComplexity"))
    }

    fun testIsInspectionActiveReturnsTrueWhenNoActiveKey() {
        writeConfig("""{"CyclomaticComplexity": {"threshold": 5}}""")

        assertTrue(config.isInspectionActive("PhpCyclomaticComplexity"))
    }

    fun testIsInspectionActiveReturnsFalseWhenSetToFalse() {
        writeConfig("""{"CyclomaticComplexity": {"active": false}}""")

        assertFalse(config.isInspectionActive("PhpCyclomaticComplexity"))
    }

    fun testIsInspectionActiveReturnsTrueWhenSetToTrue() {
        writeConfig("""{"CyclomaticComplexity": {"active": true}}""")

        assertTrue(config.isInspectionActive("PhpCyclomaticComplexity"))
    }

    fun testIsFileExcludedReturnsFalseWhenNoConfig() {
        val file = createFileUnderProject("test.php")

        assertFalse(config.isFileExcluded(file, "PhpCyclomaticComplexity"))
    }

    fun testIsFileExcludedReturnsFalseWhenNoExcludeBlock() {
        writeConfig("""{"CyclomaticComplexity": {"threshold": 5}}""")
        val file = createFileUnderProject("test.php")

        assertFalse(config.isFileExcluded(file, "PhpCyclomaticComplexity"))
    }

    fun testIsFileExcludedMatchesGlobalPathPattern() {
        writeConfig(
            """
            {
                "exclude": {
                    "paths": ["*.generated.php"]
                }
            }
            """,
        )
        val file = createFileUnderProject("Foo.generated.php")

        assertTrue(config.isFileExcluded(file, "PhpCyclomaticComplexity"))
    }

    fun testIsFileExcludedDoesNotMatchNonMatchingPath() {
        writeConfig(
            """
            {
                "exclude": {
                    "paths": ["*.generated.php"]
                }
            }
            """,
        )
        val file = createFileUnderProject("Foo.php")

        assertFalse(config.isFileExcluded(file, "PhpCyclomaticComplexity"))
    }

    fun testIsFileExcludedMatchesRuleSpecificPattern() {
        writeConfig(
            """
            {
                "exclude": {
                    "rules": {
                        "CyclomaticComplexity": ["*.legacy.php"]
                    }
                }
            }
            """,
        )
        val file = createFileUnderProject("Service.legacy.php")

        assertTrue(config.isFileExcluded(file, "PhpCyclomaticComplexity"))
    }

    fun testIsFileExcludedRulePatternDoesNotAffectOtherRules() {
        writeConfig(
            """
            {
                "exclude": {
                    "rules": {
                        "CyclomaticComplexity": ["*.legacy.php"]
                    }
                }
            }
            """,
        )
        val file = createFileUnderProject("Service.legacy.php")

        assertFalse(config.isFileExcluded(file, "PhpMethodTooLong"))
    }

    fun testConfigIsCachedBetweenCalls() {
        writeConfig("""{"CyclomaticComplexity": {"threshold": 5}}""")

        val first = config.getInspectionConfig("PhpCyclomaticComplexity")
        val second = config.getInspectionConfig("PhpCyclomaticComplexity")

        assertEquals(first.toString(), second.toString())
    }

    fun testConfigReloadsAfterFileChange() {
        writeConfig("""{"CyclomaticComplexity": {"threshold": 5}}""")
        assertEquals(5, config.getInspectionConfig("PhpCyclomaticComplexity")!!.get("threshold").asInt)

        Thread.sleep(1100)
        writeConfig("""{"CyclomaticComplexity": {"threshold": 99}}""")

        assertEquals(99, config.getInspectionConfig("PhpCyclomaticComplexity")!!.get("threshold").asInt)
    }

    fun testMalformedConfigReturnsNull() {
        writeConfig("this is not json")

        assertNull(config.getInspectionConfig("PhpCyclomaticComplexity"))
    }

    private fun writeConfig(content: String) {
        val basePath = project.basePath ?: error("Project basePath is null")
        val dir = File(basePath)
        if (!dir.exists()) dir.mkdirs()
        File(dir, "detekt-php.json").writeText(content.trimIndent())
    }

    private fun createFileUnderProject(name: String): VirtualFile {
        val basePath = project.basePath ?: error("Project basePath is null")
        val dir = File(basePath)
        if (!dir.exists()) dir.mkdirs()
        val file = File(dir, name)
        file.writeText("<?php")
        return LocalFileSystem.getInstance().refreshAndFindFileByIoFile(file)
            ?: error("Could not find VirtualFile for $file")
    }
}
