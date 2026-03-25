package com.github.imsuperlative.intellijdetektphp.inspections

import com.intellij.codeInspection.ProblemsHolder
import com.intellij.codeInspection.options.OptPane
import com.intellij.psi.PsiElementVisitor
import com.jetbrains.php.lang.inspections.PhpInspection
import com.jetbrains.php.lang.psi.elements.PhpClass
import com.jetbrains.php.lang.psi.elements.PhpModifier
import com.jetbrains.php.lang.psi.visitors.PhpElementVisitor

private const val DEFAULT_THRESHOLD = 15
private const val SHORT_NAME = "PhpTooManyMethods"

class TooManyMethodsInspection : PhpInspection() {
    @JvmField
    var threshold: Int = DEFAULT_THRESHOLD

    @JvmField
    var ignorePrivate: Boolean = false

    override fun getShortName(): String = SHORT_NAME

    override fun getOptionsPane(): OptPane =
        OptPane.pane(
            OptPane.number("threshold", "Maximum methods per class", 1, 100),
            OptPane.checkbox("ignorePrivate", "Ignore private methods"),
        )

    override fun buildVisitor(
        holder: ProblemsHolder,
        isOnTheFly: Boolean,
    ): PsiElementVisitor =
        object : PhpElementVisitor() {
            override fun visitPhpClass(clazz: PhpClass) {
                val methods =
                    clazz.ownMethods.filter { method ->
                        val isPrivate = ignorePrivate && method.modifier.access == PhpModifier.Access.PRIVATE
                        val isDeprecated = method.isDeprecated
                        !isPrivate && !isDeprecated
                    }
                val methodCount = methods.size
                if (methodCount > threshold) {
                    holder.registerProblem(
                        clazz.nameIdentifier ?: clazz,
                        "Class has $methodCount methods (threshold: $threshold)",
                    )
                }
            }
        }
}
