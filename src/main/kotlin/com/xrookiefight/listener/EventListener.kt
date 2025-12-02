package com.xrookiefight.listener

import cn.nukkit.event.EventHandler
import cn.nukkit.event.Listener
import cn.nukkit.event.player.PlayerJoinEvent
import cn.nukkit.event.player.PlayerQuitEvent
import com.xrookiefight.VanishPNX

class EventListener : Listener {

    @EventHandler
    fun onJoin(event: PlayerJoinEvent) {
        val player = event.player

        if (VanishPNX.isVanished(player) && VanishPNX.instance.config.getBoolean("enable-join")){
            event.setJoinMessage("")
        }
    }

    @EventHandler
    fun onQuit(event: PlayerQuitEvent) {
        val player = event.player

        if (VanishPNX.isVanished(player) && VanishPNX.instance.config.getBoolean("enable-quit")){
            event.setQuitMessage("")
        }
    }
}
