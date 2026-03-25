package com.github.imsuperlative.intellijdetektphp.util

import com.intellij.psi.PsiElement
import com.jetbrains.php.lang.lexer.PhpTokenTypes
import com.jetbrains.php.lang.psi.elements.BinaryExpression
import com.jetbrains.php.lang.psi.elements.Catch
import com.jetbrains.php.lang.psi.elements.DoWhile
import com.jetbrains.php.lang.psi.elements.Else
import com.jetbrains.php.lang.psi.elements.ElseIf
import com.jetbrains.php.lang.psi.elements.For
import com.jetbrains.php.lang.psi.elements.ForeachStatement
import com.jetbrains.php.lang.psi.elements.If
import com.jetbrains.php.lang.psi.elements.PhpCase
import com.jetbrains.php.lang.psi.elements.PhpClass
import com.jetbrains.php.lang.psi.elements.PhpMatchExpression
import com.jetbrains.php.lang.psi.elements.PhpSwitch
import com.jetbrains.php.lang.psi.elements.TernaryExpression
import com.jetbrains.php.lang.psi.elements.Try
import com.jetbrains.php.lang.psi.elements.While
import com.jetbrains.php.lang.psi.elements.Function as PhpFunction

/**
 * Counts cyclomatic complexity for a function/method.
 * Starts at 1 (base path) and increments for each decision point.
 */
fun calculateCyclomaticComplexity(function: PhpFunction): Int {
    var complexity = 1
    walkFunctionBody(function) { element ->
        when (element) {
            is If,
            is ElseIf,
            is For,
            is ForeachStatement,
            is While,
            is DoWhile,
            is Catch,
            is PhpCase,
            -> {
                complexity++
            }

            is BinaryExpression -> {
                val op = element.operationType
                if (isLogicalOperator(op) || op == PhpTokenTypes.opCOALESCE) {
                    complexity++
                }
            }

            is TernaryExpression -> {
                complexity++
            }
        }
    }
    return complexity
}

/**
 * Counts cognitive complexity for a function/method (SonarSource algorithm).
 * Penalizes nesting depth more than flat control flow.
 */
fun calculateCognitiveComplexity(root: PhpFunction): Int =
    CognitiveComplexityWalker()
        .apply { walk(root, 0) }
        .complexity

/**
 * Calculates the maximum nesting depth within a function body.
 */
fun calculateMaxNestingDepth(function: PhpFunction): Int {
    var maxDepth = 0

    fun walk(
        element: PsiElement,
        depth: Int,
    ) {
        var child = element.firstChild
        while (child != null) {
            if (child is PhpFunction || child is PhpClass) {
                child = child.nextSibling
                continue
            }

            val newDepth = if (isNestingConstruct(child)) depth + 1 else depth
            if (newDepth > maxDepth) maxDepth = newDepth
            walk(child, newDepth)

            child = child.nextSibling
        }
    }

    walk(function, 0)
    return maxDepth
}

private class CognitiveComplexityWalker {
    var complexity: Int = 0

    fun walk(
        element: PsiElement,
        nesting: Int,
    ) {
        var child = element.firstChild
        while (child != null) {
            if (child !is PhpFunction && child !is PhpClass) {
                processChild(child, nesting)
            }
            child = child.nextSibling
        }
    }

    private fun processChild(
        child: PsiElement,
        nesting: Int,
    ) {
        val category = classifyElement(child)
        when (category) {
            ElementCategory.NESTING -> {
                complexity += 1 + nesting
                walk(child, nesting + 1)
            }

            ElementCategory.STRUCTURAL -> {
                complexity += 1
                walk(child, nesting)
            }

            ElementCategory.HYBRID -> {
                complexity += 1 + nesting
                walk(child, nesting)
            }

            ElementCategory.NONE -> {
                checkLogicalOperator(child)
                walk(child, nesting)
            }
        }
    }

    private fun checkLogicalOperator(element: PsiElement) {
        if (element !is BinaryExpression) return
        val op = element.operationType
        if (isLogicalOperator(op) || op == PhpTokenTypes.opCOALESCE) {
            complexity++
        }
    }
}

private enum class ElementCategory { NESTING, STRUCTURAL, HYBRID, NONE }

private fun classifyElement(element: PsiElement): ElementCategory =
    when (element) {
        is If,
        is For,
        is ForeachStatement,
        is While,
        is DoWhile,
        is PhpSwitch,
        is PhpMatchExpression,
        is Catch,
        -> ElementCategory.NESTING

        is ElseIf,
        is Else,
        -> ElementCategory.STRUCTURAL

        is TernaryExpression -> ElementCategory.HYBRID

        else -> ElementCategory.NONE
    }

private fun isNestingConstruct(element: PsiElement): Boolean =
    element is If ||
        element is For ||
        element is ForeachStatement ||
        element is While ||
        element is DoWhile ||
        element is PhpSwitch ||
        element is PhpMatchExpression ||
        element is Try ||
        element is Catch
