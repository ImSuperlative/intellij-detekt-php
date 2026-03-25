package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.util.walkFunctionBody
import com.intellij.codeInspection.ProblemsHolder
import com.intellij.codeInspection.options.OptPane
import com.intellij.psi.PsiElementVisitor
import com.jetbrains.php.lang.inspections.PhpInspection
import com.jetbrains.php.lang.psi.elements.Method
import com.jetbrains.php.lang.psi.elements.PhpThrowExpression
import com.jetbrains.php.lang.psi.visitors.PhpElementVisitor
import com.jetbrains.php.lang.psi.elements.Function as PhpFunction

private const val DEFAULT_MAX_THROW_COUNT = 2
private const val SHORT_NAME = "PhpThrowsCount"

class ThrowsCountInspection : PhpInspection() {
    @JvmField
    var maxThrowCount: Int = DEFAULT_MAX_THROW_COUNT

    override fun getShortName(): String = SHORT_NAME

    override fun getOptionsPane(): OptPane =
        OptPane.pane(
            OptPane.number("maxThrowCount", "Maximum throw statements", 1, 50),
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
        var throwCount = 0
        walkFunctionBody(function) { element ->
            if (element is PhpThrowExpression) {
                throwCount++
            }
        }
        if (throwCount > maxThrowCount) {
            holder.registerProblem(
                function.nameIdentifier ?: function,
                "Function has $throwCount throw statements (max: $maxThrowCount)",
            )
        }
    }
}
