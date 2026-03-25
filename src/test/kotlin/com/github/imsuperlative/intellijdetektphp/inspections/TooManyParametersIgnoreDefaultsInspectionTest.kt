package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.DetektPhpLightCodeFixture

class TooManyParametersIgnoreDefaultsInspectionTest : DetektPhpLightCodeFixture() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(
            TooManyParametersInspection().apply {
                functionThreshold = 3
                ignoreDefaultParameters = true
            },
        )
    }

    fun testIgnoreDefaults() {
        myFixture.testHighlighting(true, false, true, "inspections/tooManyParametersIgnoreDefaults.php")
    }
}
