package com.kingbrezz.rtp.internal.depends.regionPlugins;

import org.bukkit.Location;

public class RTP_Pueblos implements RegionPluginCheck {
   public boolean check(Location loc) {
      if (!REGIONPLUGINS.PUEBLOS.isEnabled()) return true;
      try {
         Object pueblos = RegionPluginReflection.staticCall("me.RonanCraft.Pueblos.Pueblos", "getInstance");
         Object handler = RegionPluginReflection.call(pueblos, "getClaimHandler");
         return RegionPluginReflection.call(handler, "getClaimMain", loc) == null;
      } catch (Exception e) {
         e.printStackTrace();
         return true;
      }
   }
}
