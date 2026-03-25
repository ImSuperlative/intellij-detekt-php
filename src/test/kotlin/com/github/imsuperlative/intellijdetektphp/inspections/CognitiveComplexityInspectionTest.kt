package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.DetektPhpLightCodeFixture
import com.intellij.testFramework.TestDataPath

@TestDataPath("\$CONTENT_ROOT/src/test/testData")
class CognitiveComplexityInspectionTest : DetektPhpLightCodeFixture() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(CognitiveComplexityInspection().apply { threshold = 5 })
    }

    fun testAboveThreshold() {
        myFixture.testHighlighting(true, false, true, "inspections/cognitiveComplexityAbove.php")
    }

    fun testBelowThreshold() {
        myFixture.testHighlighting(true, false, true, "inspections/cognitiveComplexityBelow.php")
    }

    fun testNestingPenalty() {
        myFixture.testHighlighting(true, false, true, "inspections/cognitiveComplexityNesting.php")
    }
}
