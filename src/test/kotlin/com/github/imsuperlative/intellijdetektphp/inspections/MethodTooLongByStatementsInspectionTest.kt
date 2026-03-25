package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.DetektPhpLightCodeFixture

class MethodTooLongByStatementsInspectionTest : DetektPhpLightCodeFixture() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(
            MethodTooLongInspection().apply {
                threshold = 3
                countByLines = false
            },
        )
    }

    fun testByStatements() {
        myFixture.testHighlighting(true, false, true, "inspections/methodTooLongByStatements.php")
    }
}
