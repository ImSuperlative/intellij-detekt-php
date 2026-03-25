package com.github.imsuperlative.intellijdetektphp.config

import com.google.gson.JsonObject
import com.intellij.codeInspection.LocalInspectionTool
import java.lang.reflect.Field

/**
 * Applies config file overrides to an inspection's @JvmField properties.
 * Call this from buildVisitor() to pick up project-level config.
 */
fun applyConfigOverrides(
    inspection: LocalInspectionTool,
    config: JsonObject?,
) {
    if (config == null) return

    val clazz = inspection.javaClass
    config
        .entrySet()
        .filter { it.key != "active" }
        .mapNotNull { (key, value) -> clazz.findFieldOrNull(key)?.let { it to value.asString } }
        .forEach { (field, rawValue) -> applyFieldValue(inspection, field, rawValue) }
}

private fun Class<*>.findFieldOrNull(name: String): Field? =
    try {
        getField(name)
    } catch (_: NoSuchFieldException) {
        null
    }

private fun applyFieldValue(
    target: Any,
    field: Field,
    rawValue: String,
) {
    try {
        when (field.type) {
            Int::class.javaPrimitiveType, Int::class.java -> field.setInt(target, rawValue.toInt())
            Boolean::class.javaPrimitiveType, Boolean::class.java -> field.setBoolean(target, rawValue.toBoolean())
        }
    } catch (_: Exception) {
        // Invalid value, skip
    }
}
