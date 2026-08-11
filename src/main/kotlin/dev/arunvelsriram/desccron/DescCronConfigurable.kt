package dev.arunvelsriram.desccron

import com.intellij.openapi.options.Configurable
import java.awt.BorderLayout
import javax.swing.Box
import javax.swing.BoxLayout
import javax.swing.JComboBox
import javax.swing.JLabel
import javax.swing.JPanel
import java.time.ZoneId

class DescCronConfigurable : Configurable {
    private lateinit var panel: JPanel
    private lateinit var timezoneCombo: JComboBox<ZoneId>
    private val settings = DescCronSettings.instance

    override fun getDisplayName(): String = "DescCron"

    override fun createComponent(): JPanel {
        panel = JPanel(BorderLayout())
        timezoneCombo = JComboBox(ZoneId.getAvailableZoneIds().map { ZoneId.of(it) }.toTypedArray())
        try {
            timezoneCombo.selectedItem = ZoneId.of(settings.timezone)
        } catch (e: Exception) {
            timezoneCombo.selectedItem = ZoneId.systemDefault()
        }

        val labelPanel = JPanel()
        labelPanel.layout = BoxLayout(labelPanel, BoxLayout.X_AXIS)
        labelPanel.add(JLabel("Timezone: "))
        labelPanel.add(timezoneCombo)
        panel.add(labelPanel, BorderLayout.CENTER)
        return panel
    }

    override fun isModified(): Boolean {
        return (timezoneCombo.selectedItem as? ZoneId)?.id != settings.timezone
    }

    override fun apply() {
        settings.timezone = (timezoneCombo.selectedItem as? ZoneId)?.id ?: ZoneId.systemDefault().id
    }

    override fun reset() {
        try {
            timezoneCombo.selectedItem = ZoneId.of(settings.timezone)
        } catch (e: Exception) {
            timezoneCombo.selectedItem = ZoneId.systemDefault()
        }
    }

    override fun disposeUIResources() {}
}
