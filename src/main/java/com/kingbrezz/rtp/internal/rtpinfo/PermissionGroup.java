package com.kingbrezz.rtp.internal.rtpinfo;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.internal.rtpinfo.worlds.WorldPermissionGroup;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.World;

public class PermissionGroup {
   String groupName;
   private final HashMap<String, WorldPermissionGroup> worlds = new HashMap();

   public PermissionGroup(Map.Entry<?, ?> fields) {
      this.groupName = fields.getKey().toString();
      RTP.debug("- Permission Group: " + this.groupName);
      Object value = fields.getValue();

      for(Object worldList : (ArrayList)value) {
         for(Object hash : ((HashMap)worldList).entrySet()) {
            Map.Entry worldFields = (Map.Entry)hash;
            RTP.debug("- -- World: " + worldFields.getKey());
            World world = Bukkit.getWorld(worldFields.getKey().toString());
            if (world != null) {
               WorldPermissionGroup permissionGroup = new WorldPermissionGroup(this.groupName, world, worldFields);
               this.worlds.put(worldFields.getKey().toString(), permissionGroup);
            } else {
               RTP.debug("- - The Permission Group '" + this.groupName + "'s world '" + worldFields.getKey() + "' does not exist! Permission Group not loaded...");
            }
         }
      }

   }

   public HashMap<String, WorldPermissionGroup> getWorlds() {
      return this.worlds;
   }
}
