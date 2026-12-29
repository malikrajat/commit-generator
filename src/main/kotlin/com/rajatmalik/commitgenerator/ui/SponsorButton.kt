package com.rajatmalik.commitgenerator.ui

import com.intellij.ide.BrowserUtil
import com.intellij.util.ui.JBUI
import com.rajatmalik.commitgenerator.core.Product
import java.awt.Color
import java.awt.Cursor
import java.awt.Font
import java.awt.Graphics
import java.awt.Graphics2D
import java.awt.RenderingHints
import javax.swing.JButton

/**
 * GitHub Sponsors button rendered in GitHub Sponsors pink with a heart.
 *
 * Shown in the tool window and the settings page. Clicking it only opens the
 * sponsor page in the system browser; it never sends project data or starts a
 * background request.
 */
class SponsorButton(
    text: String = "\u2665 Sponsor on GitHub",
    private val onSponsor: () -> Unit = { BrowserUtil.browse(Product.SPONSOR_URL) },
) : JButton(text) {
    init {
        toolTipText = "Open GitHub Sponsors to support ${Product.NAME} development."
        font = JBUI.Fonts.label().deriveFont(Font.BOLD, 12f)
        foreground = Color.WHITE
        cursor = Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        isContentAreaFilled = false
        isBorderPainted = false
        isFocusPainted = false
        isOpaque = false
        isRolloverEnabled = true
        border = JBUI.Borders.empty(5, 12)
        addActionListener { onSponsor() }
    }

    override fun paintComponent(g: Graphics) {
        val g2 = g.create() as Graphics2D
        try {
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON)
            g2.color = if (model.isPressed || model.isRollover) HOVER else BASE
            g2.fillRoundRect(0, 0, width, height, height, height)
            if (hasFocus()) {
                g2.color = FOCUS
                g2.drawRoundRect(1, 1, width - 3, height - 3, height, height)
            }
        } finally {
            g2.dispose()
        }
        super.paintComponent(g)
    }

    private companion object {
        val BASE = Color(0xEA4AAA)
        val HOVER = Color(0xD23C95)
        val FOCUS = Color(0x9C1F6E)
    }
}
