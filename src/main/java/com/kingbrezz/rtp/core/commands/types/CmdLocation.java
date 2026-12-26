package com.kingbrezz.rtp.core.commands.types;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.core.commands.RTPCommand;
import com.kingbrezz.rtp.core.commands.RTPCommandHelpable;
import com.kingbrezz.rtp.core.rtp.RTP_TYPE;
import com.kingbrezz.rtp.internal.PermissionCheck;
import com.kingbrezz.rtp.internal.PermissionNode;
import com.kingbrezz.rtp.internal.helpers.HelperRTP;
import com.kingbrezz.rtp.internal.messages.MessagesCore;
import com.kingbrezz.rtp.internal.messages.MessagesHelp;
import com.kingbrezz.rtp.internal.messages.MessagesUsage;
import com.kingbrezz.rtp.internal.rtpinfo.worlds.RTPWorld;
import com.kingbrezz.rtp.internal.rtpinfo.worlds.WorldLocation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class CmdLocation implements RTPCommand, RTPCommandHelpable {
   public String getName() {
      return "location";
   }

   public void execute(CommandSender sendi, String label, String[] args) {
      if (args.length == 2) {
         if (sendi instanceof Player) {
            Player p = (Player)sendi;

            for(Map.Entry<String, RTPWorld> location : getLocations(sendi, p.getWorld()).entrySet()) {
               if (((String)location.getKey()).equalsIgnoreCase(args[1].toLowerCase())) {
                  HelperRTP.tp(p, sendi, (World)null, (List)null, RTP_TYPE.COMMAND, false, false, (WorldLocation)location.getValue());
                  return;
               }
            }

            this.usage(sendi, label);
         } else {
            sendi.sendMessage("Console is not able to execute this command! Try '/rtp help'");
         }
      } else if (args.length == 3 && PermissionNode.RTP_OTHER.check(sendi)) {
         Player p = Bukkit.getPlayer(args[2]);
         if (p != null && p.isOnline()) {
            for(Map.Entry<String, RTPWorld> location : getLocations(sendi, (World)null).entrySet()) {
               if (((String)location.getKey()).equalsIgnoreCase(args[1].toLowerCase())) {
                  HelperRTP.tp(p, sendi, (World)null, (List)null, RTP_TYPE.COMMAND, false, false, (WorldLocation)location.getValue());
                  return;
               }
            }

            this.usage(sendi, label);
         } else if (p != null) {
            MessagesCore.NOTONLINE.send(sendi, args[1]);
         } else {
            this.usage(sendi, label);
         }
      } else {
         this.usage(sendi, label);
      }

   }

   public List<String> tabComplete(CommandSender sendi, String[] args) {
      List<String> list = new ArrayList();
      if (args.length == 2) {
         Player p = (Player)sendi;

         for(String location_name : getLocations(sendi, p.getWorld()).keySet()) {
            if (location_name.toLowerCase().startsWith(args[1].toLowerCase())) {
               list.add(location_name);
            }
         }
      } else if (args.length == 3 && PermissionNode.RTP_OTHER.check(sendi)) {
         for(Player p : Bukkit.getOnlinePlayers()) {
            if (p.getName().toLowerCase().startsWith(args[2].toLowerCase())) {
               list.add(p.getName());
            }
         }
      }

      return list;
   }

   @NotNull
   public PermissionNode permission() {
      return PermissionNode.LOCATION;
   }

   public void usage(CommandSender sendi, String label) {
      MessagesUsage.LOCATION.send(sendi, label);
   }

   public static HashMap<String, RTPWorld> getLocations(CommandSender sendi, @Nullable World world) {
      HashMap<String, RTPWorld> locations = new HashMap();
      boolean needPermission = RTP.getInstance().getSettings().isLocationNeedPermission();
      boolean needSameWorld = RTP.getInstance().getSettings().isUseLocationsInSameWorld();
      if (needSameWorld) {
         needSameWorld = !PermissionNode.BYPASS_LOCATION.check(sendi);
      }

      for(Map.Entry<String, RTPWorld> location : RTP.getInstance().getRTP().getRTPworldLocations().entrySet()) {
         boolean add = true;
         if (needPermission) {
            add = PermissionCheck.getLocation(sendi, (String)location.getKey());
         }

         if (add && needSameWorld) {
            add = world == null || ((RTPWorld)location.getValue()).getWorld().equals(world);
         }

         if (add) {
            locations.put((String)location.getKey(), (RTPWorld)location.getValue());
         }
      }

      return locations;
   }

   public String getHelp() {
      return MessagesHelp.LOCATION.get();
   }

   public boolean enabled() {
      return RTP.getInstance().getSettings().isLocationEnabled();
   }
}
