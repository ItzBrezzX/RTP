package com.kingbrezz.rtp.internal.depends.regionPlugins;

import me.RonanCraft.Pueblos.Pueblos;
import org.bukkit.Location;

public class RTP_Pueblos implements RegionPluginCheck {
   public boolean check(Location loc) {
      boolean result = true;
      if (REGIONPLUGINS.PUEBLOS.isEnabled()) {
         try {
            result = Pueblos.getInstance().getClaimHandler().getClaimMain(loc) == null;
         } catch (Exception e) {
            e.printStackTrace();
         }
      }

      return result;
   }
}
