package com.kingbrezz.rtp.core.commands.types;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.core.commands.RTPCommand;
import com.kingbrezz.rtp.core.commands.RTPCommandHelpable;
import com.kingbrezz.rtp.internal.PermissionCheck;
import com.kingbrezz.rtp.internal.PermissionNode;
import com.kingbrezz.rtp.internal.helpers.HelperRTP_Info;
import com.kingbrezz.rtp.internal.messages.MessagesCore;
import com.kingbrezz.rtp.internal.messages.MessagesHelp;
import com.kingbrezz.rtp.internal.messages.MessagesUsage;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class CmdWorld implements RTPCommand, RTPCommandHelpable {
   public String getName() {
      return "world";
   }

   public void execute(CommandSender sendi, String label, String[] args) {
      if (args.length >= 2) {
         World world = Bukkit.getWorld(args[1]);
         if (world == null) {
            world = Bukkit.getWorld(args[1].replace("_", " "));
         }

         if (world != null) {
            CmdTeleport.teleport(sendi, label, world, HelperRTP_Info.getBiomes(args, 2, sendi));
         } else {
            MessagesCore.NOTEXIST.send(sendi, args[1]);
         }
      } else {
         this.usage(sendi, label);
      }

   }

   public List<String> tabComplete(CommandSender sendi, String[] args) {
      List<String> list = new ArrayList();
      if (args.length == 2) {
         for(World w : Bukkit.getWorlds()) {
            String _wName = w.getName().replace(" ", "_");
            if (w.getName().startsWith(args[1]) && !RTP.getInstance().getRTP().getDisabledWorlds().contains(_wName) && PermissionCheck.getAWorld(sendi, _wName)) {
               list.add(_wName);
            }
         }
      } else if (args.length >= 3 && PermissionNode.BIOME.check(sendi)) {
         HelperRTP_Info.addBiomes(list, args);
      }

      return list;
   }

   @NotNull
   public PermissionNode permission() {
      return PermissionNode.WORLD;
   }

   public void usage(CommandSender sendi, String label) {
      MessagesUsage.WORLD.send(sendi, label);
   }

   public String getHelp() {
      return MessagesHelp.WORLD.get();
   }
}
