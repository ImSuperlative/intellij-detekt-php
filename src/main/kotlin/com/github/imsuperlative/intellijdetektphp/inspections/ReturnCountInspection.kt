package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.util.walkFunctionBody
import com.intellij.codeInspection.ProblemsHolder
import com.intellij.codeInspection.options.OptPane
import com.intellij.psi.PsiElementVisitor
import com.jetbrains.php.lang.inspections.PhpInspection
import com.jetbrains.php.lang.psi.elements.Method
import com.jetbrains.php.lang.psi.elements.PhpReturn
import com.jetbrains.php.lang.psi.visitors.PhpElementVisitor
import com.jetbrains.php.lang.psi.elements.Function as PhpFunction

private const val DEFAULT_MAX_RETURN_COUNT = 3
private const val SHORT_NAME = "PhpReturnCount"

class ReturnCountInspection : PhpInspection() {
    @JvmField
    var maxReturnCount: Int = DEFAULT_MAX_RETURN_COUNT

    override fun getShortName(): String = SHORT_NAME

    override fun getOptionsPane(): OptPane =
        OptPane.pane(
            OptPane.number("maxReturnCount", "Maximum return statements", 1, 50),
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
        var returnCount = 0
        walkFunctionBody(function) { element ->
            if (element is PhpReturn) {
                returnCount++
            }
        }
        if (returnCount > maxReturnCount) {
            holder.registerProblem(
                function.nameIdentifier ?: function,
                "Function has $returnCount return statements (max: $maxReturnCount)",
            )
        }
    }
}
