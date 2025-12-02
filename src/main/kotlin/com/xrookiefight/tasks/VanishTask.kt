package com.xrookiefight.tasks

import cn.nukkit.Server
import cn.nukkit.entity.data.EntityFlag
import cn.nukkit.entity.effect.Effect
import cn.nukkit.entity.effect.EffectType
import cn.nukkit.scheduler.Task
import com.xrookiefight.VanishPNX

class VanishTask : Task() {

    override fun onRun(currentTick: Int) {

        val filter = Server.getInstance().onlinePlayers.values
            .filter { it.spawned }
            .filter { VanishPNX.isVanished(it) }

        if (filter.isEmpty()) return

        filter.forEach {
            if (VanishPNX.instance.config.getBoolean("night-vision")){
                val effect = Effect.get(EffectType.NIGHT_VISION)
                effect.duration = 20 * 15
                effect.amplifier = 255
                it.addEffect(effect)
            }

            it.sendPopupJukebox(VanishPNX.instance.config.getString("hud-message"))
            it.setDataFlag(EntityFlag.SILENT, true)

            Server.getInstance().removePlayerListData(it.uniqueId)
            Server.getInstance().network.pong.playerCount(Server.getInstance().onlinePlayers.size).update()

            Server.getInstance().onlinePlayers.values.forEach { plr ->
                if (plr.hasPermission("vanish.see")) plr.showPlayer(it)
                else plr.hidePlayer(it)
            }
        }
    }
}
