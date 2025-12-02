package com.xrookiefight.event

import cn.nukkit.Player
import cn.nukkit.Server
import cn.nukkit.event.Cancellable
import cn.nukkit.event.plugin.PluginEvent
import com.xrookiefight.VanishPNX

class PlayerUnvanishedEvent(val player: Player) : PluginEvent(VanishPNX.instance), Cancellable {
    fun call() = Server.getInstance().pluginManager.callEvent(this)
}
