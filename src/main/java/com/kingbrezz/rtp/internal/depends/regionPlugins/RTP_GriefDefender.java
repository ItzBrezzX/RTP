package com.kingbrezz.rtp.internal.depends.regionPlugins;

import com.griefdefender.api.GriefDefender;
import com.griefdefender.api.claim.Claim;
import org.bukkit.Location;

public class RTP_GriefDefender implements RegionPluginCheck {
   public boolean check(Location loc) {
      boolean result = true;
      if (REGIONPLUGINS.GRIEFDEFENDER.isEnabled()) {
         try {
            for(Claim claim : GriefDefender.getCore().getAllClaims()) {
               if (claim.contains(loc.getBlockX(), loc.getBlockY(), loc.getBlockZ())) {
                  result = false;
                  break;
               }
            }
         } catch (Exception e) {
            e.printStackTrace();
         }
      }

      return result;
   }
}
