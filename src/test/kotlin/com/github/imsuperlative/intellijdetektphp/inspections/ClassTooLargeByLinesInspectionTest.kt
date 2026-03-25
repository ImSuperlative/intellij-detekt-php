package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.DetektPhpLightCodeFixture

class ClassTooLargeByLinesInspectionTest : DetektPhpLightCodeFixture() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(
            ClassTooLargeInspection().apply {
                threshold = 5
                countByLines = true
            },
        )
    }

    fun testByLines() {
        myFixture.testHighlighting(true, false, true, "inspections/classTooLargeByLines.php")
    }
}
