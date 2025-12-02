package com.xrookiefight

import cn.nukkit.Player
import cn.nukkit.Server
import cn.nukkit.entity.data.EntityFlag
import cn.nukkit.network.protocol.PlayerListPacket
import cn.nukkit.plugin.PluginBase
import com.xrookiefight.command.VanishCommand
import com.xrookiefight.event.*
import com.xrookiefight.listener.EventListener
import com.xrookiefight.tasks.VanishTask

class VanishPNX : PluginBase() {

    companion object {
        const val PREFIX = "§9VanishPNX §8» §r"

        val vanishedPlayers: MutableList<Player> = mutableListOf()

        lateinit var instance: VanishPNX
        private set

        fun setVanish(player: Player, value: Boolean) {
            if (value) {
                val event = PlayerVanishedEvent(player)
                event.call()

                if (event.isCancelled) return

                if (instance.config.getBoolean("enable-leave")){
                    player.server.broadcastMessage(instance.config.getString("leave-message").replace("%name", player.name))
                }

                if (!vanishedPlayers.contains(player)) {
                    vanishedPlayers.add(player)
                }
            } else {
                val event = PlayerUnvanishedEvent(player)
                event.call()

                if (event.isCancelled) return

                if (instance.config.getBoolean("enable-join")){
                    player.server.broadcastMessage(instance.config.getString("join-message").replace("%name", player.name))
                }

                player.setDataFlag(EntityFlag.SILENT, false)
                Server.getInstance().onlinePlayers.values.forEach { it.showPlayer(player) }

                Server.getInstance().updatePlayerListData(
                    player.uniqueId,
                    player.id,
                    player.displayName,
                    player.skin,
                    player.loginChainData.xuid,
                    player.locatorBarColor
                )
                Server.getInstance().network.pong.playerCount(Server.getInstance().onlinePlayers.size).update()
                vanishedPlayers.remove(player)
            }
        }

        fun isVanished(player: Player): Boolean
                = vanishedPlayers.contains(player)
    }

    override fun onEnable() {
        instance = this
        saveDefaultConfig()

        server.commandMap.register("VanishPNX", VanishCommand())
        server.scheduler.scheduleRepeatingTask(VanishTask(), 10)
        server.pluginManager.registerEvents(EventListener(), this)
    }

}
