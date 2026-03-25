package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.util.countLogicalOperators
import com.github.imsuperlative.intellijdetektphp.util.extractCondition
import com.github.imsuperlative.intellijdetektphp.util.walkFunctionBody
import com.intellij.codeInspection.ProblemsHolder
import com.intellij.codeInspection.options.OptPane
import com.intellij.psi.PsiElementVisitor
import com.jetbrains.php.lang.inspections.PhpInspection
import com.jetbrains.php.lang.psi.elements.Method
import com.jetbrains.php.lang.psi.visitors.PhpElementVisitor
import com.jetbrains.php.lang.psi.elements.Function as PhpFunction

private const val DEFAULT_THRESHOLD = 3
private const val SHORT_NAME = "PhpComplexCondition"

class ComplexConditionInspection : PhpInspection() {
    @JvmField
    var threshold: Int = DEFAULT_THRESHOLD

    override fun getShortName(): String = SHORT_NAME

    override fun getOptionsPane(): OptPane =
        OptPane.pane(
            OptPane.number("threshold", "Maximum logical operators", 1, 20),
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
            val condition = extractCondition(element) ?: return@walkFunctionBody
            val count = countLogicalOperators(condition)
            if (count > threshold) {
                holder.registerProblem(
                    condition,
                    "Condition has $count logical operators (threshold: $threshold)",
                )
            }
        }
    }
}
