package com.kingbrezz.rtp.internal.depends.regionPlugins;

import com.kingbrezz.rtp.RTP;
import me.angeschossen.lands.api.LandsIntegration;
import org.bukkit.Location;

public class RTP_Lands implements RegionPluginCheck {
   public boolean check(Location loc) {
      boolean result = true;
      if (REGIONPLUGINS.LANDS.isEnabled()) {
         try {
            result = LandsIntegration.of(RTP.getInstance()).getArea(loc) == null;
         } catch (Exception e) {
            e.printStackTrace();
         }
      }

      return result;
   }
}
