package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.DetektPhpLightCodeFixture
import com.intellij.testFramework.TestDataPath

@TestDataPath("\$CONTENT_ROOT/src/test/testData")
class MethodTooLongInspectionTest : DetektPhpLightCodeFixture() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(
            MethodTooLongInspection().apply {
                threshold = 5
                countByLines = false
            },
        )
    }

    fun testAboveThreshold() {
        myFixture.testHighlighting(true, false, true, "inspections/methodTooLongAbove.php")
    }

    fun testBelowThreshold() {
        myFixture.testHighlighting(true, false, true, "inspections/methodTooLongBelow.php")
    }
}
