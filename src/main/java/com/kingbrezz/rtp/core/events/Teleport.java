package com.kingbrezz.rtp.core.events;

import com.kingbrezz.rtp.internal.player.HelperPlayer;
import com.kingbrezz.rtp.internal.player.playerdata.PlayerData;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerTeleportEvent;

public class Teleport {
   static void tpEvent(PlayerTeleportEvent e) {
      Player p = e.getPlayer();
      PlayerData data = HelperPlayer.getData(p);
   }
}
