package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.util.countClassLinesOfCode
import com.github.imsuperlative.intellijdetektphp.util.countStatements
import com.intellij.codeInspection.ProblemsHolder
import com.intellij.psi.PsiElementVisitor
import com.jetbrains.php.lang.inspections.PhpInspection
import com.jetbrains.php.lang.psi.elements.PhpClass
import com.jetbrains.php.lang.psi.visitors.PhpElementVisitor

private const val DEFAULT_THRESHOLD = 300

class ClassTooLargeInspection : PhpInspection() {
    @JvmField
    var threshold: Int = DEFAULT_THRESHOLD

    @JvmField
    var countByLines: Boolean = true

    override fun buildVisitor(
        holder: ProblemsHolder,
        isOnTheFly: Boolean,
    ): PsiElementVisitor =
        object : PhpElementVisitor() {
            override fun visitPhpClass(clazz: PhpClass) {
                val count = if (countByLines) {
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
