package com.kingbrezz.rtp.core.rtp;

import com.kingbrezz.rtp.internal.file.FileOther;
import com.kingbrezz.rtp.internal.rtpinfo.PermissionGroup;
import com.kingbrezz.rtp.internal.rtpinfo.worlds.RTPWorld;
import com.kingbrezz.rtp.internal.rtpinfo.worlds.WORLD_TYPE;
import com.kingbrezz.rtp.internal.rtpinfo.worlds.WorldCustom;
import com.kingbrezz.rtp.internal.rtpinfo.worlds.WorldDefault;
import com.kingbrezz.rtp.internal.rtpinfo.worlds.WorldLocation;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.bukkit.Bukkit;
import org.jetbrains.annotations.NotNull;

public class RTPLoader {
   static void loadWorlds(@NotNull WorldDefault defaultWorld, @NotNull HashMap<String, RTPWorld> customWorlds) {
      defaultWorld.load();
      customWorlds.clear();
      com.kingbrezz.rtp.RTP.debug("Loading Custom Worlds...");

      try {
         FileOther.FILETYPE config = FileOther.FILETYPE.CONFIG;

         for(Map<?, ?> m : config.getMapList("CustomWorlds")) {
            for(Map.Entry<?, ?> entry : m.entrySet()) {
               String world = entry.getKey().toString();
               AtomicBoolean exists = new AtomicBoolean(false);
               Bukkit.getWorlds().forEach((w) -> {
                  if (w.getName().equals(world)) {
                     exists.set(true);
                  }

               });
               if (exists.get()) {
                  com.kingbrezz.rtp.RTP.debug("Custom World '" + world + "' registered:");
                  customWorlds.put(world, new WorldCustom(Bukkit.getWorld(world)));
               } else {
                  com.kingbrezz.rtp.RTP.debug("[WARN] - Custom World '" + world + "' was not registered because world does NOT exist");
               }
            }
         }
      } catch (Exception var10) {
      }

   }

   static void loadOverrides(@NotNull HashMap<String, String> overriden) {
      com.kingbrezz.rtp.RTP.debug("Loading Overrides...");
      overriden.clear();

      try {
         FileOther.FILETYPE config = FileOther.FILETYPE.CONFIG;

         for(Map<?, ?> m : config.getMapList("Overrides")) {
            for(Map.Entry<?, ?> entry : m.entrySet()) {
               overriden.put(entry.getKey().toString(), entry.getValue().toString());
               if (getPl().getSettings().isDebug()) {
                  getPl().getLogger().info("- Override '" + entry.getKey() + "' -> '" + entry.getValue() + "' added");
               }

               if (Bukkit.getWorld(entry.getValue().toString()) == null) {
                  getPl().getLogger().warning("The world `" + entry.getValue() + "` doesn't seem to exist! Please update `" + entry.getKey() + "'s` override! Maybe there are capital letters?");
               }
            }
         }
      } catch (Exception var7) {
      }

   }

   static void loadWorldTypes(@NotNull HashMap<String, WORLD_TYPE> world_type) {
      com.kingbrezz.rtp.RTP.debug("Loading World Types...");
      world_type.clear();

      try {
         FileOther.FILETYPE config = FileOther.FILETYPE.CONFIG;

         for(Map<?, ?> m : config.getMapList("WorldType")) {
            for(Map.Entry<?, ?> entry : m.entrySet()) {
               try {
                  String world = entry.getKey().toString();
                  WORLD_TYPE type = WORLD_TYPE.valueOf(entry.getValue().toString().toUpperCase());
                  world_type.put(world, type);
                  com.kingbrezz.rtp.RTP.debug("- World Type for '" + world + "' set to '" + type + "'");
               } catch (IllegalArgumentException var13) {
                  StringBuilder valids = new StringBuilder();

                  for(WORLD_TYPE type : WORLD_TYPE.values()) {
                     valids.append(type.name()).append(", ");
                  }

                  valids.replace(valids.length() - 2, valids.length(), "");
                  getPl().getLogger().severe("World Type for '" + entry.getKey() + "' is INVALID '" + entry.getValue() + "'. Valid ID's are: " + valids);
               }
            }
         }
      } catch (Exception e) {
         e.printStackTrace();
      }

   }

   static void loadLocations(@NotNull HashMap<String, RTPWorld> worlds) {
      worlds.clear();
      FileOther.FILETYPE config = FileOther.FILETYPE.LOCATIONS;
      if (com.kingbrezz.rtp.RTP.getInstance().getSettings().isLocationEnabled()) {
         com.kingbrezz.rtp.RTP.debug("Loading Locations...");

         for(Map<?, ?> m : config.getMapList("Locations")) {
            for(Map.Entry<?, ?> entry : m.entrySet()) {
               WorldLocation location = new WorldLocation(entry.getKey().toString());
               if (location.isValid()) {
                  worlds.put(entry.getKey().toString(), location);
                  com.kingbrezz.rtp.RTP.debug("- Location '" + entry.getKey() + "' registered");
               }
            }
         }

      }
   }

   static void loadPermissionGroups(@NotNull HashMap<String, PermissionGroup> permissionGroup) {
      permissionGroup.clear();
      FileOther.FILETYPE config = FileOther.FILETYPE.CONFIG;
      if (getPl().getSettings().isPermissionGroupEnabled()) {
         com.kingbrezz.rtp.RTP.debug("Loading Permission Groups...");

         try {
            for(Map<?, ?> m : config.getMapList("PermissionGroup.Groups")) {
               for(Map.Entry<?, ?> entry : m.entrySet()) {
                  String group = entry.getKey().toString();
                  permissionGroup.put(group, new PermissionGroup(entry));
               }
            }
         } catch (Exception var8) {
         }

      }
   }

   private static com.kingbrezz.rtp.RTP getPl() {
      return com.kingbrezz.rtp.RTP.getInstance();
   }
}
