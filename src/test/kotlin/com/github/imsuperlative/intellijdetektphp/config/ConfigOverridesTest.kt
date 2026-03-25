package com.github.imsuperlative.intellijdetektphp.config

import com.google.gson.JsonObject
import com.google.gson.JsonParser
import com.intellij.codeInspection.LocalInspectionTool
import com.intellij.codeInspection.ProblemsHolder
import com.intellij.psi.PsiElementVisitor
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ConfigOverridesTest {
    /** Dummy inspection with @JvmField properties to test config application */
    class FakeInspection : LocalInspectionTool() {
        @JvmField
        var threshold: Int = 10

        @JvmField
        var enabled: Boolean = true

        override fun buildVisitor(
            holder: ProblemsHolder,
            isOnTheFly: Boolean,
        ): PsiElementVisitor = PsiElementVisitor.EMPTY_VISITOR
    }

    @Test
    fun `applies int field from config`() {
        val inspection = FakeInspection()
        val config = parseJson("""{"threshold": "25"}""")

        applyConfigOverrides(inspection, config)

        assertEquals(25, inspection.threshold)
    }

    @Test
    fun `applies boolean field from config`() {
        val inspection = FakeInspection()
        val config = parseJson("""{"enabled": "false"}""")

        applyConfigOverrides(inspection, config)

        assertEquals(false, inspection.enabled)
    }

    @Test
    fun `applies multiple fields at once`() {
        val inspection = FakeInspection()
        val config = parseJson("""{"threshold": "5", "enabled": "false"}""")

        applyConfigOverrides(inspection, config)

        assertEquals(5, inspection.threshold)
        assertEquals(false, inspection.enabled)
    }

    @Test
    fun `skips active key`() {
        val inspection = FakeInspection()
        val config = parseJson("""{"active": "false", "threshold": "20"}""")

        applyConfigOverrides(inspection, config)

        // threshold applied, but "active" was skipped (no such field, and it's filtered out)
        assertEquals(20, inspection.threshold)
    }

    @Test
    fun `handles null config gracefully`() {
        val inspection = FakeInspection()

        applyConfigOverrides(inspection, null)

        // defaults unchanged
        assertEquals(10, inspection.threshold)
        assertTrue(inspection.enabled)
    }

    @Test
    fun `ignores unknown config keys`() {
        val inspection = FakeInspection()
        val config = parseJson("""{"nonExistentField": "42"}""")

        applyConfigOverrides(inspection, config)

        // defaults unchanged
        assertEquals(10, inspection.threshold)
        assertTrue(inspection.enabled)
    }

    @Test
    fun `ignores invalid int value`() {
        val inspection = FakeInspection()
        val config = parseJson("""{"threshold": "not_a_number"}""")

        applyConfigOverrides(inspection, config)

        // default unchanged due to parse failure
        assertEquals(10, inspection.threshold)
    }

    @Test
    fun `empty config object changes nothing`() {
        val inspection = FakeInspection()
        val config = JsonObject()

        applyConfigOverrides(inspection, config)

        assertEquals(10, inspection.threshold)
        assertTrue(inspection.enabled)
    }

    private fun parseJson(json: String): JsonObject = JsonParser.parseString(json).asJsonObject
}
