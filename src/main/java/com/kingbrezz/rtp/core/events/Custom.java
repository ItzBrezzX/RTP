package com.kingbrezz.rtp.core.events;

import com.kingbrezz.rtp.internal.customEvents.RTP_TeleportPostEvent;
import com.kingbrezz.rtp.internal.depends.DepEssentials;

public class Custom {
   static void postRTP(RTP_TeleportPostEvent e) {
      DepEssentials.setBackLocation(e.getPlayer(), e.getOldLocation());
   }
}
