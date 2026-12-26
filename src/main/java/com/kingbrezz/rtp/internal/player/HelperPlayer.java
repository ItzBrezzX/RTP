package com.kingbrezz.rtp.internal.player;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.internal.player.playerdata.PlayerData;
import org.bukkit.entity.Player;

public class HelperPlayer {
   public static PlayerData getData(Player p) {
      return getPl().getPlayerDataManager().getData(p);
   }

   public static void unload(Player p) {
      getPl().getPlayerDataManager().clear(p);
   }

   private static RTP getPl() {
      return RTP.getInstance();
   }
}
