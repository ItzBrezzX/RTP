package com.kingbrezz.rtp.internal.depends.regionPlugins;

import org.bukkit.Location;

public class RTP_Residence implements RegionPluginCheck {
   public boolean check(Location loc) {
      if (!REGIONPLUGINS.RESIDENCE.isEnabled()) return true;
      try {
         Object residence = RegionPluginReflection.staticCall("com.bekvon.bukkit.residence.Residence", "getInstance");
         Object manager = RegionPluginReflection.call(residence, "getResidenceManagerAPI");
         return RegionPluginReflection.call(manager, "getByLoc", loc) == null;
      } catch (Exception e) {
         e.printStackTrace();
         return true;
      }
   }
}
