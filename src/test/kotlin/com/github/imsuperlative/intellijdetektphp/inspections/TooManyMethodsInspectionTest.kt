package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.DetektPhpLightCodeFixture
import com.intellij.testFramework.TestDataPath

@TestDataPath("\$CONTENT_ROOT/src/test/testData")
class TooManyMethodsInspectionTest : DetektPhpLightCodeFixture() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(TooManyMethodsInspection().apply { threshold = 3 })
    }

    fun testAboveThreshold() {
        myFixture.testHighlighting(true, false, true, "inspections/tooManyMethodsAbove.php")
    }

    fun testBelowThreshold() {
        myFixture.testHighlighting(true, false, true, "inspections/tooManyMethodsBelow.php")
    }
}
