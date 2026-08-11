package dev.arunvelsriram.desccron

import com.intellij.openapi.application.ApplicationManager
import com.intellij.openapi.components.PersistentStateComponent
import com.intellij.openapi.components.State
import com.intellij.openapi.components.Storage
import com.intellij.util.xmlb.XmlSerializerUtil
import org.jdom.Element
import java.time.ZoneId

@State(name = "DescCronSettings", storages = [Storage("DescCron.xml")])
class DescCronSettings : PersistentStateComponent<Element> {
    var timezone: String = ZoneId.systemDefault().id

    override fun getState(): Element? {
        val element = Element("state")
        XmlSerializerUtil.writeBean(element, this)
        return element
    }

    override fun loadState(state: Element) {
        XmlSerializerUtil.copyBean(state, this)
    }

    companion object {
        val instance: DescCronSettings by lazy {
            ApplicationManager.getApplication().getService(DescCronSettings::class.java)
        }
    }
}
