package com.github.imsuperlative.intellijdetektphp.util

import com.github.imsuperlative.intellijdetektphp.DetektPhpLightCodeFixture
import com.intellij.psi.PsiElement
import com.intellij.psi.util.PsiTreeUtil
import com.jetbrains.php.lang.lexer.PhpTokenTypes
import com.jetbrains.php.lang.psi.elements.If
import com.jetbrains.php.lang.psi.elements.PhpClass
import com.jetbrains.php.lang.psi.elements.While
import com.jetbrains.php.lang.psi.elements.Function as PhpFunction

class PsiTraversalTest : DetektPhpLightCodeFixture() {
    fun testWalkFunctionBodyVisitsElements() {
        val visited = mutableListOf<PsiElement>()
        walkFunctionBody(loadFunction()) { visited.add(it) }
        assertTrue(visited.isNotEmpty())
    }

    fun testWalkFunctionBodySkipsNestedFunctions() {
        val functions = mutableListOf<PhpFunction>()
        walkFunctionBody(loadFunction()) { if (it is PhpFunction) functions.add(it) }
        assertTrue(functions.isEmpty())
    }

    fun testIsLogicalOperatorAnd() {
        assertTrue(isLogicalOperator(PhpTokenTypes.opAND))
    }

    fun testIsLogicalOperatorOr() {
        assertTrue(isLogicalOperator(PhpTokenTypes.opOR))
    }

    fun testIsLogicalOperatorLitAnd() {
        assertTrue(isLogicalOperator(PhpTokenTypes.opLIT_AND))
    }

    fun testIsLogicalOperatorLitOr() {
        assertTrue(isLogicalOperator(PhpTokenTypes.opLIT_OR))
    }

    fun testIsLogicalOperatorLitXor() {
        assertTrue(isLogicalOperator(PhpTokenTypes.opLIT_XOR))
    }

    fun testIsLogicalOperatorReturnsFalseForPlus() {
        assertFalse(isLogicalOperator(PhpTokenTypes.opPLUS))
    }

    fun testIsLogicalOperatorReturnsFalseForNull() {
        assertFalse(isLogicalOperator(null))
    }

    fun testCountStatementsSimple() {
        assertEquals(3, countStatements(loadFunction()))
    }

    fun testCountStatementsEmpty() {
        assertEquals(0, countStatements(loadFunction()))
    }

    fun testCountStatementsNested() {
        assertEquals(3, countStatements(loadFunction()))
    }

    fun testCountLinesOfCodeSimple() {
        assertEquals(4, countLinesOfCode(loadFunction()))
    }

    fun testCountLinesOfCodeIgnoresBlanks() {
        assertEquals(4, countLinesOfCode(loadFunction()))
    }

    fun testCountClassLinesOfCode() {
        val clazz = PsiTreeUtil.findChildOfType(loadFile(), PhpClass::class.java)!!
        assertEquals(8, countClassLinesOfCode(clazz))
    }

    fun testExtractConditionFromIf() {
        val ifStatement = PsiTreeUtil.findChildOfType(loadFile(), If::class.java)!!
        assertNotNull(extractCondition(ifStatement))
    }

    fun testExtractConditionFromWhile() {
        val whileStatement = PsiTreeUtil.findChildOfType(loadFile(), While::class.java)!!
        assertNotNull(extractCondition(whileStatement))
    }

    fun testExtractConditionFromUnsupportedReturnsNull() {
        assertNull(extractCondition(loadFunction()))
    }

    fun testCountLogicalOperators() {
        val ifStatement = PsiTreeUtil.findChildOfType(loadFile(), If::class.java)!!
        assertEquals(3, countLogicalOperators(extractCondition(ifStatement)!!))
    }

    fun testCountLogicalOperatorsZeroWhenNone() {
        val ifStatement = PsiTreeUtil.findChildOfType(loadFile(), If::class.java)!!
        assertEquals(0, countLogicalOperators(extractCondition(ifStatement)!!))
    }

    private fun loadFile() = myFixture.configureByFile("util/${getTestName(true)}.php")

    private fun loadFunction(): PhpFunction {
        val path = "util/${getTestName(true)}.php"
        val psiFile = myFixture.configureByFile(path)
        return PsiTreeUtil.findChildOfType(psiFile, PhpFunction::class.java)
            ?: error("No PhpFunction found in $path")
    }
}
