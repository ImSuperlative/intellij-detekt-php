package com.github.imsuperlative.intellijdetektphp.util

import com.github.imsuperlative.intellijdetektphp.DetektPhpLightCodeFixture
import com.intellij.psi.util.PsiTreeUtil
import com.jetbrains.php.lang.psi.elements.Function as PhpFunction

class ComplexityCalculatorsTest : DetektPhpLightCodeFixture() {
    fun testCyclomaticSimple() {
        assertEquals(1, calculateCyclomaticComplexity(loadFunction()))
    }

    fun testCyclomaticBranches() {
        assertEquals(6, calculateCyclomaticComplexity(loadFunction()))
    }

    fun testCyclomaticLogical() {
        assertEquals(5, calculateCyclomaticComplexity(loadFunction()))
    }

    fun testCyclomaticTernary() {
        assertEquals(2, calculateCyclomaticComplexity(loadFunction()))
    }

    fun testCyclomaticLoops() {
        assertEquals(4, calculateCyclomaticComplexity(loadFunction()))
    }

    fun testCyclomaticSkipsNestedFunction() {
        assertEquals(1, calculateCyclomaticComplexity(loadFunction()))
    }

    fun testCognitiveSimple() {
        assertEquals(0, calculateCognitiveComplexity(loadFunction()))
    }

    fun testCognitiveNested() {
        assertEquals(3, calculateCognitiveComplexity(loadFunction()))
    }

    fun testCognitiveStructural() {
        assertEquals(3, calculateCognitiveComplexity(loadFunction()))
    }

    fun testCognitiveHybridTernary() {
        assertEquals(3, calculateCognitiveComplexity(loadFunction()))
    }

    fun testCognitiveLogical() {
        assertEquals(3, calculateCognitiveComplexity(loadFunction()))
    }

    fun testNestingFlat() {
        assertEquals(0, calculateMaxNestingDepth(loadFunction()))
    }

    fun testNestingDeep() {
        assertEquals(3, calculateMaxNestingDepth(loadFunction()))
    }

    fun testNestingWithTryCatch() {
        assertEquals(2, calculateMaxNestingDepth(loadFunction()))
    }

    fun testNestingSkipsNestedFunction() {
        assertEquals(0, calculateMaxNestingDepth(loadFunction()))
    }

    private fun loadFunction(): PhpFunction {
        val path = "util/${getTestName(true)}.php"
        val psiFile = myFixture.configureByFile(path)
        return PsiTreeUtil.findChildOfType(psiFile, PhpFunction::class.java)
            ?: error("No PhpFunction found in $path")
    }
}
