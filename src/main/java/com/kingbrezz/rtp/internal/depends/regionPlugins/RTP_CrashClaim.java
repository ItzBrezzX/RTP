package com.kingbrezz.rtp.internal.depends.regionPlugins;

import org.bukkit.Location;

public class RTP_CrashClaim implements RegionPluginCheck {
   public boolean check(Location loc) {
      if (!REGIONPLUGINS.CRASH_CLAIM.isEnabled()) return true;
      try {
         Object plugin = RegionPluginReflection.staticCall("net.crashcraft.crashclaim.CrashClaim", "getPlugin");
         Object api = RegionPluginReflection.call(plugin, "getApi");
         return RegionPluginReflection.call(api, "getClaim", loc) == null;
      } catch (Exception e) {
         e.printStackTrace();
         return true;
      }
   }
}
