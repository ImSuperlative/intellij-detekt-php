package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.DetektPhpLightCodeFixture
import com.intellij.testFramework.TestDataPath

@TestDataPath("\$CONTENT_ROOT/src/test/testData")
class LoopWithTooManyJumpStatementsInspectionTest : DetektPhpLightCodeFixture() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(
            LoopWithTooManyJumpStatementsInspection().apply { maxJumpCount = 1 },
        )
    }

    fun testAboveThreshold() {
        myFixture.testHighlighting(true, false, true, "inspections/loopJumpStatementsAbove.php")
    }

    fun testBelowThreshold() {
        myFixture.testHighlighting(true, false, true, "inspections/loopJumpStatementsBelow.php")
    }

    fun testAllLoopTypes() {
        myFixture.testHighlighting(true, false, true, "inspections/loopJumpStatementsAllLoopTypes.php")
    }
}
