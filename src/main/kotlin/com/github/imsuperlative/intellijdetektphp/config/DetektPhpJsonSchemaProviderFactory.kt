package com.github.imsuperlative.intellijdetektphp.config

import com.intellij.openapi.project.Project
import com.intellij.openapi.vfs.VfsUtil
import com.intellij.openapi.vfs.VirtualFile
import com.jetbrains.jsonSchema.extension.JsonSchemaFileProvider
import com.jetbrains.jsonSchema.extension.JsonSchemaProviderFactory
import com.jetbrains.jsonSchema.extension.SchemaType

private const val CONFIG_FILE_NAME = "detekt-php.json"
private const val SCHEMA_RESOURCE_PATH = "/schemas/detekt-php.schema.json"

class DetektPhpJsonSchemaProviderFactory : JsonSchemaProviderFactory {
    override fun getProviders(project: Project): List<JsonSchemaFileProvider> = listOf(DetektPhpJsonSchemaFileProvider())
}

private class DetektPhpJsonSchemaFileProvider : JsonSchemaFileProvider {
    override fun isAvailable(file: VirtualFile): Boolean = file.name == CONFIG_FILE_NAME

    override fun getName(): String = "Detekt for PHP"

    override fun getSchemaFile(): VirtualFile? = javaClass.getResource(SCHEMA_RESOURCE_PATH)?.let(VfsUtil::findFileByURL)

    override fun getSchemaType(): SchemaType = SchemaType.embeddedSchema
}
