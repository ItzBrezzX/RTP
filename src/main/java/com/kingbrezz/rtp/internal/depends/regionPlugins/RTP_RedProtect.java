package com.kingbrezz.rtp.internal.depends.regionPlugins;

import org.bukkit.Location;

public class RTP_RedProtect implements RegionPluginCheck {
   public boolean check(Location loc) {
      if (!REGIONPLUGINS.REDPROTECT.isEnabled()) return true;
      try {
         Object plugin = RegionPluginReflection.staticCall("br.net.fabiozumbi12.RedProtect.Bukkit.RedProtect", "get");
         Object api = RegionPluginReflection.call(plugin, "getAPI");
         return RegionPluginReflection.call(api, "getRegion", loc) == null;
      } catch (Exception e) {
         e.printStackTrace();
         return true;
      }
   }
}
