package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.DetektPhpLightCodeFixture
import java.io.File

class DetektPhpInspectionTest : DetektPhpLightCodeFixture() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(CyclomaticComplexityInspection().apply { threshold = 3 })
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

    fun testDetektPhpInspectionInactive() {
        writeConfig("""{"CyclomaticComplexity": {"active": false}}""")
        myFixture.testHighlighting(true, false, true, "inspections/detektPhpInspectionInactive.php")
    }

    fun testDetektPhpInspectionConfigOverride() {
        writeConfig("""{"CyclomaticComplexity": {"threshold": "1"}}""")
        myFixture.testHighlighting(true, false, true, "inspections/detektPhpInspectionConfigOverride.php")
    }

    fun testDetektPhpInspectionExcluded() {
        writeConfig(
            """
            {
                "exclude": {
                    "paths": ["**/detektPhpInspectionExcluded.php"]
                }
            }
            """,
        )
        myFixture.testHighlighting(true, false, true, "inspections/detektPhpInspectionExcluded.php")
    }

    private fun writeConfig(content: String) {
        val basePath = project.basePath ?: error("Project basePath is null")
        val dir = File(basePath)
        if (!dir.exists()) dir.mkdirs()
        File(dir, "detekt-php.json").writeText(content.trimIndent())
    }
}
