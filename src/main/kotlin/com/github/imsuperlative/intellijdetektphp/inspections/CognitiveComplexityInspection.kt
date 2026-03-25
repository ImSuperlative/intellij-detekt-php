package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.util.calculateCognitiveComplexity
import com.intellij.codeInspection.ProblemsHolder
import com.intellij.codeInspection.options.OptPane
import com.intellij.psi.PsiElementVisitor
import com.jetbrains.php.lang.inspections.PhpInspection
import com.jetbrains.php.lang.psi.elements.Method
import com.jetbrains.php.lang.psi.visitors.PhpElementVisitor
import com.jetbrains.php.lang.psi.elements.Function as PhpFunction

class CognitiveComplexityInspection : PhpInspection() {
    @JvmField
    var threshold: Int = DEFAULT_THRESHOLD

    override fun getShortName(): String = SHORT_NAME

    override fun getOptionsPane(): OptPane =
        OptPane.pane(
            OptPane.number("threshold", "Complexity threshold", 1, 100),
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
        val complexity = calculateCognitiveComplexity(function)
        if (complexity > threshold) {
            holder.registerProblem(
                function.nameIdentifier ?: function,
                "Cognitive complexity is $complexity (threshold: $threshold)",
            )
        }
    }

    companion object {
        const val SHORT_NAME = "PhpCognitiveComplexity"
        private const val DEFAULT_THRESHOLD = 15
    }
}
