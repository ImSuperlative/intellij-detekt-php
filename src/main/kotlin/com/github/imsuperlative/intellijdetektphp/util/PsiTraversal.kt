package com.github.imsuperlative.intellijdetektphp.util

import com.intellij.psi.PsiElement
import com.intellij.psi.tree.IElementType
import com.jetbrains.php.lang.lexer.PhpTokenTypes
import com.jetbrains.php.lang.psi.elements.BinaryExpression
import com.jetbrains.php.lang.psi.elements.DoWhile
import com.jetbrains.php.lang.psi.elements.ElseIf
import com.jetbrains.php.lang.psi.elements.GroupStatement
import com.jetbrains.php.lang.psi.elements.If
import com.jetbrains.php.lang.psi.elements.PhpClass
import com.jetbrains.php.lang.psi.elements.PhpPsiElement
import com.jetbrains.php.lang.psi.elements.While
import com.jetbrains.php.lang.psi.elements.Function as PhpFunction

/**
 * Walks all descendants of [root], invoking [visitor] on each.
 * Skips nested function/closure/anonymous-class bodies to keep
 * metrics scoped to the current function.
 */
fun walkFunctionBody(
    root: PsiElement,
    visitor: (PsiElement) -> Unit,
) {
    var child = root.firstChild
    while (child != null) {
        if (child is PhpFunction || child is PhpClass) {
            child = child.nextSibling
            continue
        }
        visitor(child)
        walkFunctionBody(child, visitor)
        child = child.nextSibling
    }
}

/**
 * Returns true if [operationType] is a logical operator (&&, ||, and, or, xor).
 */
fun isLogicalOperator(operationType: IElementType?): Boolean =
    operationType == PhpTokenTypes.opAND ||
        operationType == PhpTokenTypes.opOR ||
        operationType == PhpTokenTypes.opLIT_AND ||
        operationType == PhpTokenTypes.opLIT_OR ||
        operationType == PhpTokenTypes.opLIT_XOR

/**
 * Counts statements in a function body.
 * A statement is any PhpPsiElement that is a direct child of a GroupStatement.
 */
fun countStatements(function: PhpFunction): Int {
    var count = 0
    walkFunctionBody(function) { element ->
        val parent = element.parent
        if (parent is GroupStatement && element is PhpPsiElement) {
            count++
        }
    }
    return count
}

/**
 * Counts non-blank lines of code in a function body.
 */
fun countLinesOfCode(function: PhpFunction): Int {
    val body = function.children.firstOrNull { it is GroupStatement } ?: return 0
    return body.text.lines().count { it.isNotBlank() }
}

/**
 * Counts non-blank lines of code in a class.
 */
fun countClassLinesOfCode(clazz: PhpClass): Int = clazz.text.lines().count { it.isNotBlank() }

/**
 * Extracts the condition expression from a control structure, or null.
 */
fun extractCondition(element: PsiElement): PsiElement? =
    when (element) {
        is If -> element.condition
        is ElseIf -> element.condition
        is While -> element.condition
        is DoWhile -> element.condition
        else -> null
    }

/**
 * Counts logical operators within an expression tree.
 */
fun countLogicalOperators(element: PsiElement): Int {
    var count = 0

    fun walk(el: PsiElement) {
        if (el is BinaryExpression && isLogicalOperator(el.operationType)) {
            count++
        }
        var child = el.firstChild
        while (child != null) {
            walk(child)
            child = child.nextSibling
        }
    }
    walk(element)
    return count
}
