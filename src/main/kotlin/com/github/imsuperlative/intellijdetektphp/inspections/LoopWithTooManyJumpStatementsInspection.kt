package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.util.walkFunctionBody
import com.intellij.codeInspection.ProblemsHolder
import com.intellij.codeInspection.options.OptPane
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiElementVisitor
import com.jetbrains.php.lang.inspections.PhpInspection
import com.jetbrains.php.lang.psi.elements.DoWhile
import com.jetbrains.php.lang.psi.elements.For
import com.jetbrains.php.lang.psi.elements.ForeachStatement
import com.jetbrains.php.lang.psi.elements.Method
import com.jetbrains.php.lang.psi.elements.PhpBreak
import com.jetbrains.php.lang.psi.elements.PhpContinue
import com.jetbrains.php.lang.psi.elements.While
import com.jetbrains.php.lang.psi.visitors.PhpElementVisitor
import com.jetbrains.php.lang.psi.elements.Function as PhpFunction

private const val DEFAULT_MAX_JUMP_COUNT = 1
private const val SHORT_NAME = "PhpLoopWithTooManyJumpStatements"

class LoopWithTooManyJumpStatementsInspection : PhpInspection() {
    @JvmField
    var maxJumpCount: Int = DEFAULT_MAX_JUMP_COUNT

    override fun getShortName(): String = SHORT_NAME

    override fun getOptionsPane(): OptPane =
        OptPane.pane(
            OptPane.number("maxJumpCount", "Maximum jump statements per loop", 1, 20),
        )

    override fun buildVisitor(
        holder: ProblemsHolder,
        isOnTheFly: Boolean,
    ): PsiElementVisitor =
        object : PhpElementVisitor() {
            override fun visitPhpMethod(method: Method) = checkFunction(method, holder)

            override fun visitPhpFunction(function: PhpFunction) = checkFunction(function, holder)
        }

    private fun checkFunction(
        function: PhpFunction,
        holder: ProblemsHolder,
    ) {
        walkFunctionBody(function) { element ->
            if (isLoop(element)) {
                val jumpCount = countJumpStatements(element)
                if (jumpCount > maxJumpCount) {
                    holder.registerProblem(
                        element.firstChild ?: element,
                        "Loop has $jumpCount jump statements (max: $maxJumpCount)",
                    )
                }
            }
        }
    }
}

private fun isLoop(element: PsiElement): Boolean =
    element is For ||
        element is ForeachStatement ||
        element is While ||
        element is DoWhile

private fun countJumpStatements(loop: PsiElement): Int {
    var count = 0

    fun walk(element: PsiElement) {
        var child = element.firstChild
        while (child != null) {
            if (isLoop(child)) {
                child = child.nextSibling
                continue
            }
            if (child is PhpBreak || child is PhpContinue) {
                count++
            }
            walk(child)
            child = child.nextSibling
        }
    }
    walk(loop)
    return count
}
