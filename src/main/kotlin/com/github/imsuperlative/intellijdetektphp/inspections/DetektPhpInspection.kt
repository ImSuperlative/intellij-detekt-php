package com.github.imsuperlative.intellijdetektphp.inspections

import com.github.imsuperlative.intellijdetektphp.config.DetektPhpConfig
import com.github.imsuperlative.intellijdetektphp.config.applyConfigOverrides
import com.intellij.codeInspection.ProblemsHolder
import com.intellij.psi.PsiElementVisitor
import com.jetbrains.php.lang.inspections.PhpInspection

/**
 * Base class for detekt-php inspections.
 * Applies project-level config file overrides before running.
 */
abstract class DetektPhpInspection : PhpInspection() {
    override fun buildVisitor(
        holder: ProblemsHolder,
        isOnTheFly: Boolean,
    ): PsiElementVisitor {
        val project = holder.project
        val config = DetektPhpConfig.getInstance(project)
        val inspectionConfig = config.getInspectionConfig(shortName)
        applyConfigOverrides(this, inspectionConfig)

        if (!config.isInspectionActive(shortName)) {
            return PsiElementVisitor.EMPTY_VISITOR
        }

        val file = holder.file.virtualFile
        if (file != null && config.isFileExcluded(file, shortName)) {
            return PsiElementVisitor.EMPTY_VISITOR
        }

        return buildPhpVisitor(holder, isOnTheFly)
    }

    abstract fun buildPhpVisitor(
        holder: ProblemsHolder,
        isOnTheFly: Boolean,
    ): PsiElementVisitor
}
