package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.DetektPhpLightCodeFixture
import com.intellij.testFramework.TestDataPath

@TestDataPath("\$CONTENT_ROOT/src/test/testData")
class ReturnCountInspectionTest : DetektPhpLightCodeFixture() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(
            ReturnCountInspection().apply { maxReturnCount = 2 },
        )
    }

    fun testAboveThreshold() {
        myFixture.testHighlighting(true, false, true, "inspections/returnCountAbove.php")
    }

    fun testBelowThreshold() {
        myFixture.testHighlighting(true, false, true, "inspections/returnCountBelow.php")
    }
}
