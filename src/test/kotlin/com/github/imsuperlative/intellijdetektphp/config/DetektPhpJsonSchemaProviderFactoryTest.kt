package com.github.imsuperlative.intellijdetektphp.config

import com.intellij.testFramework.fixtures.BasePlatformTestCase
import com.jetbrains.jsonSchema.extension.SchemaType

class DetektPhpJsonSchemaProviderFactoryTest : BasePlatformTestCase() {
    fun testFactoryReturnsSingleProvider() {
        val factory = DetektPhpJsonSchemaProviderFactory()
        val providers = factory.getProviders(project)

        assertEquals(1, providers.size)
    }

    fun testProviderNameIsDetektForPhp() {
        val factory = DetektPhpJsonSchemaProviderFactory()
        val provider = factory.getProviders(project).first()

        assertEquals("Detekt for PHP", provider.name)
    }

    fun testProviderIsAvailableForDetektPhpJson() {
        val factory = DetektPhpJsonSchemaProviderFactory()
        val provider = factory.getProviders(project).first()
        val file = myFixture.addFileToProject("detekt-php.json", "{}").virtualFile

        assertTrue(provider.isAvailable(file))
    }

    fun testProviderIsNotAvailableForOtherJsonFiles() {
        val factory = DetektPhpJsonSchemaProviderFactory()
        val provider = factory.getProviders(project).first()
        val file = myFixture.addFileToProject("package.json", "{}").virtualFile

        assertFalse(provider.isAvailable(file))
    }

    fun testProviderSchemaTypeIsEmbedded() {
        val factory = DetektPhpJsonSchemaProviderFactory()
        val provider = factory.getProviders(project).first()

        assertEquals(SchemaType.embeddedSchema, provider.schemaType)
    }

    fun testProviderSchemaFileIsNotNull() {
        val factory = DetektPhpJsonSchemaProviderFactory()
        val provider = factory.getProviders(project).first()

        assertNotNull(provider.schemaFile)
    }
}
