package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.DetektPhpLightCodeFixture

class TooManyMethodsIgnorePrivateInspectionTest : DetektPhpLightCodeFixture() {
    override fun setUp() {
        super.setUp()
        myFixture.enableInspections(
            TooManyMethodsInspection().apply {
                threshold = 2
                ignorePrivate = true
            },
        )
    }

    fun testIgnorePrivate() {
        myFixture.testHighlighting(true, false, true, "inspections/tooManyMethodsIgnorePrivate.php")
    }

    fun testDeprecated() {
        myFixture.testHighlighting(true, false, true, "inspections/tooManyMethodsDeprecated.php")
    }
}
