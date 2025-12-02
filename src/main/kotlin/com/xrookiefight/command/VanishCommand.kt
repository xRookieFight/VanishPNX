package com.xrookiefight.command

import cn.nukkit.Player
import cn.nukkit.command.Command
import cn.nukkit.command.CommandSender
import com.xrookiefight.VanishPNX

class VanishCommand : Command(
    "vanish",
    "Vanish players",
    "/vanish",
    arrayOf("v")
) {
    init { permission = "vanish.use" }

    override fun execute(sender: CommandSender, commandLabel: String, args: Array<out String>): Boolean {
        if (sender !is Player) {
            sender.sendMessage(VanishPNX.PREFIX + "§cPlease use this command in-game.")
            return false
        }

        if (args.isEmpty()) {
            sendVanish(sender, null)
            return true
        } else {
            if (!sender.hasPermission("vanish.use.other")){
                sender.sendMessage(permissionMessage)
                return false
            }

            val target = sender.server.getPlayer(args[0])

            if (target != null) {
                sendVanish(sender, target)
                return true
            } else {
                sender.sendMessage(VanishPNX.PREFIX + "§cPlayer not found")
                return false
            }
        }
    }

    private fun sendVanish(sender: Player, other: Player?){
        val status = VanishPNX.isVanished(sender)
        VanishPNX.setVanish(sender, !status)

        if (status) {
            sender.server.onlinePlayers.values.filter { it.hasPermission("vanish.see") }
                .forEach {
                    it.sendMessage(
                        VanishPNX.instance.config.getString("unvanish").replace("%name", sender.name)
                    )
                }
            if (other == null) sender.sendMessage(VanishPNX.PREFIX + VanishPNX.instance.config.getString("unvanish-message"))
            else {
                other.sendMessage(VanishPNX.PREFIX + VanishPNX.instance.config.getString("unvanish-message"))
                sender.sendMessage(VanishPNX.PREFIX + VanishPNX.instance.config.getString("unvanish-other").replace("%name", other.name))
            }
        } else {
            sender.server.onlinePlayers.values.filter { it.hasPermission("vanish.see") }
                .forEach {
                    it.sendMessage(
                        VanishPNX.instance.config.getString("vanish").replace("%name", sender.name)
                    )
                }
            if (other == null) sender.sendMessage(VanishPNX.PREFIX + VanishPNX.instance.config.getString("vanish-message"))
            else {
                other.sendMessage(VanishPNX.PREFIX + VanishPNX.instance.config.getString("vanish-message"))
                sender.sendMessage(VanishPNX.PREFIX + VanishPNX.instance.config.getString("vanish-other").replace("%name", other.name))
            }
        }
    }
}
