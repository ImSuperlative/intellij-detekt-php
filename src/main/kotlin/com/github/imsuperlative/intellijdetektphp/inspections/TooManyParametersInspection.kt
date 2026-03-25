package com.github.imsuperlative.intellijdetektphp.inspections

import com.intellij.codeInspection.ProblemsHolder
import com.intellij.codeInspection.options.OptPane
import com.intellij.psi.PsiElementVisitor
import com.jetbrains.php.lang.inspections.PhpInspection
import com.jetbrains.php.lang.psi.elements.Method
import com.jetbrains.php.lang.psi.visitors.PhpElementVisitor
import com.jetbrains.php.lang.psi.elements.Function as PhpFunction

private const val DEFAULT_FUNCTION_THRESHOLD = 6
private const val DEFAULT_CONSTRUCTOR_THRESHOLD = 6
private const val SHORT_NAME = "PhpTooManyParameters"

class TooManyParametersInspection : PhpInspection() {
    @JvmField
    var functionThreshold: Int = DEFAULT_FUNCTION_THRESHOLD

    @JvmField
    var constructorThreshold: Int = DEFAULT_CONSTRUCTOR_THRESHOLD

    @JvmField
    var ignoreDefaultParameters: Boolean = false

    override fun getShortName(): String = SHORT_NAME

    override fun getOptionsPane(): OptPane =
        OptPane.pane(
            OptPane.number("functionThreshold", "Function parameter threshold", 1, 50),
            OptPane.number("constructorThreshold", "Constructor parameter threshold", 1, 50),
            OptPane.checkbox("ignoreDefaultParameters", "Ignore parameters with default values"),
        )

    override fun buildVisitor(
        holder: ProblemsHolder,
        isOnTheFly: Boolean,
    ): PsiElementVisitor =
        object : PhpElementVisitor() {
            override fun visitPhpMethod(method: Method) {
                val isConstructor = method.name == "__construct"
                val limit = if (isConstructor) constructorThreshold else functionThreshold
                checkFunction(method, holder, limit)
            }

            override fun visitPhpFunction(function: PhpFunction) {
                checkFunction(function, holder, functionThreshold)
            }
        }

    private fun checkFunction(
        function: PhpFunction,
        holder: ProblemsHolder,
        limit: Int,
    ) {
        val params =
            if (ignoreDefaultParameters) {
                function.parameters.filter { it.defaultValue == null }
            } else {
                function.parameters.toList()
            }
        val paramCount = params.size
        if (paramCount > limit) {
            holder.registerProblem(
                function.nameIdentifier ?: function,
                "Function has $paramCount parameters (threshold: $limit)",
            )
        }
    }
}
