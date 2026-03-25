package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.util.countClassLinesOfCode
import com.github.imsuperlative.intellijdetektphp.util.countStatements
import com.intellij.codeInspection.ProblemsHolder
import com.intellij.codeInspection.options.OptPane
import com.intellij.psi.PsiElementVisitor
import com.jetbrains.php.lang.inspections.PhpInspection
import com.jetbrains.php.lang.psi.elements.PhpClass
import com.jetbrains.php.lang.psi.visitors.PhpElementVisitor

private const val DEFAULT_THRESHOLD = 300
private const val SHORT_NAME = "PhpClassTooLarge"

class ClassTooLargeInspection : PhpInspection() {
    @JvmField
    var threshold: Int = DEFAULT_THRESHOLD

    @JvmField
    var countByLines: Boolean = true

    override fun getShortName(): String = SHORT_NAME

    override fun getOptionsPane(): OptPane =
        OptPane.pane(
            OptPane.number("threshold", "Maximum allowed size", 1, 5000),
            OptPane.checkbox("countByLines", "Count by lines (instead of statements)"),
        )

    override fun buildVisitor(
        holder: ProblemsHolder,
        isOnTheFly: Boolean,
    ): PsiElementVisitor =
        object : PhpElementVisitor() {
            override fun visitPhpClass(clazz: PhpClass) {
                val count =
                    if (countByLines) {
                        countClassLinesOfCode(clazz)
                    } else {
                        clazz.ownMethods.sumOf { countStatements(it) }
                    }
                val unit = if (countByLines) "lines" else "statements"
                if (count > threshold) {
                    holder.registerProblem(
                        clazz.nameIdentifier ?: clazz,
                        "Class has $count $unit (threshold: $threshold)",
                    )
                }
            }
        }
}
