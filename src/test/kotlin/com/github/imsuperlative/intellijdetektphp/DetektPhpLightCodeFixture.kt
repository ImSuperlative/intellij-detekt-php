package com.github.imsuperlative.intellijdetektphp

import com.intellij.testFramework.TestDataPath
import com.intellij.testFramework.fixtures.BasePlatformTestCase

@TestDataPath($$"$CONTENT_ROOT/testData")
abstract class DetektPhpLightCodeFixture : BasePlatformTestCase() {
    override fun getBasePath() = "src/test/testData"

    override fun getTestDataPath() = basePath
}
