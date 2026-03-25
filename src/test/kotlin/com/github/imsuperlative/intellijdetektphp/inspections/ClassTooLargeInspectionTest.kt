package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.DetektPhpLightCodeFixture
import com.intellij.testFramework.TestDataPath

@TestDataPath("\$CONTENT_ROOT/src/test/testData")
class ClassTooLargeInspectionTest : DetektPhpLightCodeFixture() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(
            ClassTooLargeInspection().apply {
                threshold = 8
                countByLines = false
            },
        )
    }

    fun testAboveThreshold() {
        myFixture.testHighlighting(true, false, true, "inspections/classTooLargeAbove.php")
    }

    fun testBelowThreshold() {
        myFixture.testHighlighting(true, false, true, "inspections/classTooLargeBelow.php")
    }
}
