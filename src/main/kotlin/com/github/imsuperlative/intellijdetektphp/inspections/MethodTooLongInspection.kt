package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.util.countLinesOfCode
import com.github.imsuperlative.intellijdetektphp.util.countStatements
import com.intellij.codeInspection.ProblemsHolder
import com.intellij.codeInspection.options.OptPane
import com.intellij.psi.PsiElementVisitor
import com.jetbrains.php.lang.inspections.PhpInspection
import com.jetbrains.php.lang.psi.elements.Method
import com.jetbrains.php.lang.psi.visitors.PhpElementVisitor
import com.jetbrains.php.lang.psi.elements.Function as PhpFunction

private const val DEFAULT_THRESHOLD = 30
private const val SHORT_NAME = "PhpMethodTooLong"

class MethodTooLongInspection : PhpInspection() {
    @JvmField
    var threshold: Int = DEFAULT_THRESHOLD

    @JvmField
    var countByLines: Boolean = true

    override fun getShortName(): String = SHORT_NAME

    override fun getOptionsPane(): OptPane =
        OptPane.pane(
            OptPane.number("threshold", "Maximum allowed length", 1, 1000),
            OptPane.checkbox("countByLines", "Count by lines (instead of statements)"),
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
        val count = if (countByLines) countLinesOfCode(function) else countStatements(function)
        val unit = if (countByLines) "lines" else "statements"
        if (count > threshold) {
            holder.registerProblem(
                function.nameIdentifier ?: function,
                "Method has $count $unit (threshold: $threshold)",
            )
        }
    }
}
