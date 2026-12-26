package com.kingbrezz.rtp.internal.depends.regionPlugins;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.plugin.Plugin;

import java.lang.reflect.Method;
import java.util.Collection;

public class RTP_GriefDefender implements RegionPluginCheck {
   @Override
   public boolean check(Location loc) {
      if (!REGIONPLUGINS.GRIEFDEFENDER.isEnabled()) {
         return true;
      }

      try {
         Plugin plugin = Bukkit.getPluginManager().getPlugin("GriefDefender");
         if (plugin == null || !plugin.isEnabled()) {
            return true;
         }

         ClassLoader loader = plugin.getClass().getClassLoader();
         Class<?> apiClass = loader.loadClass("com.griefdefender.api.GriefDefender");
         Object core = apiClass.getMethod("getCore").invoke(null);
         Object claimsObject = core.getClass().getMethod("getAllClaims").invoke(core);
         if (!(claimsObject instanceof Iterable<?>)) {
            return true;
         }

         for (Object claim : (Iterable<?>) claimsObject) {
            Method contains = claim.getClass().getMethod("contains", int.class, int.class, int.class);
            Object result = contains.invoke(claim, loc.getBlockX(), loc.getBlockY(), loc.getBlockZ());
            if (Boolean.TRUE.equals(result)) {
               return false;
            }
         }
      } catch (ClassNotFoundException ignored) {
         return true;
      } catch (Exception e) {
         e.printStackTrace();
      }

      return true;
   }
}