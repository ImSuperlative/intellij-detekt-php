package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.DetektPhpLightCodeFixture
import com.intellij.testFramework.TestDataPath

@TestDataPath("\$CONTENT_ROOT/src/test/testData")
class CyclomaticComplexityInspectionTest : DetektPhpLightCodeFixture() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(CyclomaticComplexityInspection().apply { threshold = 3 })
    }

    fun testAboveThreshold() {
        myFixture.testHighlighting(true, false, true, "inspections/cyclomaticComplexityAbove.php")
    }

    fun testBelowThreshold() {
        myFixture.testHighlighting(true, false, true, "inspections/cyclomaticComplexityBelow.php")
    }

    fun testLogicalOperators() {
        myFixture.testHighlighting(true, false, true, "inspections/cyclomaticComplexityLogical.php")
    }
}
