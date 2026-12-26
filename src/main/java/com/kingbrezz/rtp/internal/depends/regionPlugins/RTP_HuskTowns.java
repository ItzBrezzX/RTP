package com.kingbrezz.rtp.internal.depends.regionPlugins;

import org.bukkit.Location;

public class RTP_HuskTowns implements RegionPluginCheck {
   public boolean check(Location loc) {
      if (!REGIONPLUGINS.HUSKTOWNS.isEnabled()) return true;
      try {
         Object api = RegionPluginReflection.staticCall("net.william278.husktowns.api.HuskTownsAPI", "getInstance");
         return !RegionPluginReflection.isPresent(RegionPluginReflection.call(api, "getClaimAt", loc));
      } catch (Exception e) {
         e.printStackTrace();
         return true;
      }
   }
}
