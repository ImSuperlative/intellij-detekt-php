package com.github.imsuperlative.intellijdetektphp.config

import com.google.gson.JsonObject
import com.google.gson.JsonParser
import com.intellij.openapi.components.Service
import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.VirtualFile
import com.intellij.openapi.vfs.VirtualFileManager
import com.intellij.openapi.vfs.newvfs.BulkFileListener
import com.intellij.openapi.vfs.newvfs.events.VFileEvent
import java.io.File
import java.nio.file.FileSystems
import java.nio.file.Path

private const val CONFIG_FILE_NAME = "detekt-php.json"

@Service(Service.Level.PROJECT)
class DetektPhpConfig(
    private val project: Project,
) {
    private var cachedConfig: JsonObject? = null
    private var lastModified: Long = 0

    init {
        project.messageBus.connect().subscribe(
            VirtualFileManager.VFS_CHANGES,
            object : BulkFileListener {
                override fun after(events: List<VFileEvent>) {
                    if (events.any { it.file?.name == CONFIG_FILE_NAME }) {
                        invalidate()
                    }
                }
            },
        )
    }

    fun getInspectionConfig(shortName: String): JsonObject? {
        val config = loadConfig() ?: return null
        val key = shortName.removePrefix("Php")
        return config.getAsJsonObject(key)
    }

    fun isInspectionActive(shortName: String): Boolean {
        val inspectionConfig = getInspectionConfig(shortName) ?: return true
        val activeElement = inspectionConfig.get("active") ?: return true
        return activeElement.asBoolean
    }

    fun isFileExcluded(
        file: VirtualFile,
        shortName: String,
    ): Boolean {
        val config = loadConfig() ?: return false
        val excludeObj = config.getAsJsonObject("exclude") ?: return false
        val basePath = project.basePath ?: return false
        val relativePath = file.path.removePrefix(basePath).removePrefix("/")

        if (matchesPatterns(excludeObj.getAsJsonArray("paths"), relativePath)) return true

        val ruleKey = shortName.removePrefix("Php")
        val rulesObj = excludeObj.getAsJsonObject("rules") ?: return false
        return matchesPatterns(rulesObj.getAsJsonArray(ruleKey), relativePath)
    }

    private fun matchesPatterns(
        patterns: com.google.gson.JsonArray?,
        path: String,
    ): Boolean = patterns != null && patterns.any { matchGlob(it.asString, path) }

    private fun loadConfig(): JsonObject? {
        val basePath = project.basePath ?: return null
        val configFile = File(basePath, CONFIG_FILE_NAME)
        if (!configFile.exists()) return null

        val modified = configFile.lastModified()
        if (cachedConfig != null && modified == lastModified) {
            return cachedConfig
        }

        return try {
            val text = configFile.readText()
            val parsed = JsonParser.parseString(text).asJsonObject
            cachedConfig = parsed
            lastModified = modified
            parsed
        } catch (_: Exception) {
            null
        }
    }

    private fun invalidate() {
        cachedConfig = null
        lastModified = 0
    }

    companion object {
        fun getInstance(project: Project): DetektPhpConfig = project.getService(DetektPhpConfig::class.java)

        private fun matchGlob(
            pattern: String,
            path: String,
        ): Boolean =
            try {
                val matcher = FileSystems.getDefault().getPathMatcher("glob:$pattern")
                matcher.matches(Path.of(path))
            } catch (_: Exception) {
                false
            }
    }
}
