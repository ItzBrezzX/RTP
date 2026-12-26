package com.kingbrezz.rtp.core.events;

import com.kingbrezz.rtp.core.rtp.RTPSetupInformation;
import com.kingbrezz.rtp.core.rtp.RTP_TYPE;
import com.kingbrezz.rtp.internal.helpers.HelperRTP;
import com.kingbrezz.rtp.internal.rtpinfo.worlds.WorldPlayer;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerRespawnEvent;

public class Death {
   static void respawnEvent(PlayerRespawnEvent e) {
      Player p = e.getPlayer();
      WorldPlayer worldPlayer = HelperRTP.getPlayerWorld(new RTPSetupInformation(p.getWorld(), p, p, false));
      if (worldPlayer.getRTPOnDeath()) {
         HelperRTP.tp(p, p, p.getWorld(), (List)null, RTP_TYPE.FORCED, true, true);
      }

   }
}
