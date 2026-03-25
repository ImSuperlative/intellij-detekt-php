package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.DetektPhpLightCodeFixture
import com.intellij.testFramework.TestDataPath

@TestDataPath("\$CONTENT_ROOT/src/test/testData")
class TooManyParametersInspectionTest : DetektPhpLightCodeFixture() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(
            TooManyParametersInspection().apply {
                functionThreshold = 3
                constructorThreshold = 4
            },
        )
    }

    fun testAboveThreshold() {
        myFixture.testHighlighting(true, false, true, "inspections/tooManyParametersAbove.php")
    }

    fun testBelowThreshold() {
        myFixture.testHighlighting(true, false, true, "inspections/tooManyParametersBelow.php")
    }

    fun testConstructorThreshold() {
        myFixture.testHighlighting(true, false, true, "inspections/tooManyParametersConstructor.php")
    }
}
