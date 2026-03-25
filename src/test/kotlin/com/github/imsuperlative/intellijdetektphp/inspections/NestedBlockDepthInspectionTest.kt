package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.DetektPhpLightCodeFixture
import com.intellij.testFramework.TestDataPath

@TestDataPath("\$CONTENT_ROOT/src/test/testData")
class NestedBlockDepthInspectionTest : DetektPhpLightCodeFixture() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(NestedBlockDepthInspection().apply { threshold = 2 })
    }

    fun testAboveThreshold() {
        myFixture.testHighlighting(true, false, true, "inspections/nestedBlockDepthAbove.php")
    }

    fun testBelowThreshold() {
        myFixture.testHighlighting(true, false, true, "inspections/nestedBlockDepthBelow.php")
    }
}
