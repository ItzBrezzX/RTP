package com.kingbrezz.rtp.core.commands.types;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.core.commands.RTPCommand;
import com.kingbrezz.rtp.core.commands.RTPCommandHelpable;
import com.kingbrezz.rtp.core.rtp.RTP_PlayerInfo;
import com.kingbrezz.rtp.core.rtp.RTP_TYPE;
import com.kingbrezz.rtp.internal.PermissionNode;
import com.kingbrezz.rtp.internal.helpers.HelperRTP;
import com.kingbrezz.rtp.internal.messages.MessagesCore;
import com.kingbrezz.rtp.internal.messages.MessagesHelp;
import com.kingbrezz.rtp.internal.messages.MessagesUsage;
import com.kingbrezz.rtp.internal.rtpinfo.worlds.WorldLocation;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class CmdPlayer implements RTPCommand, RTPCommandHelpable {
   public String getName() {
      return "player";
   }

   public void execute(CommandSender sendi, String label, String[] args) {
      if (args.length == 2) {
         if (Bukkit.getPlayer(args[1]) != null && Bukkit.getPlayer(args[1]).isOnline()) {
            HelperRTP.tp(Bukkit.getPlayer(args[1]), sendi, Bukkit.getPlayer(args[1]).getWorld(), (List)null, RTP_TYPE.FORCED, (WorldLocation)null, new RTP_PlayerInfo());
         } else if (Bukkit.getPlayer(args[1]) != null) {
            MessagesCore.NOTONLINE.send(sendi, args[1]);
         } else {
            this.usage(sendi, label);
         }
      } else if (args.length >= 3) {
         if (Bukkit.getPlayer(args[1]) != null && Bukkit.getPlayer(args[1]).isOnline()) {
            World world = Bukkit.getWorld(args[2]);
            if (world != null) {
               HelperRTP.tp(Bukkit.getPlayer(args[1]), sendi, world, (List)null, RTP_TYPE.FORCED, (WorldLocation)null, this.getFlags(args));
            } else {
               MessagesCore.NOTEXIST.send(sendi, args[2]);
            }
         } else if (Bukkit.getPlayer(args[1]) != null) {
            MessagesCore.NOTONLINE.send(sendi, args[1]);
         } else {
            this.usage(sendi, label);
         }
      } else {
         this.usage(sendi, label);
      }

   }

   private RTP_PlayerInfo getFlags(String[] args) {
      boolean applyDelay = true;
      boolean applyCooldown = true;
      boolean checkCooldown = true;
      boolean takeMoney = true;
      boolean takeHunger = true;
      if (args.length > 3) {
         for(int i = 3; i < args.length; ++i) {
            for(RTP_PlayerInfo.RTP_PLAYERINFO_FLAG flag : RTP_PlayerInfo.RTP_PLAYERINFO_FLAG.values()) {
               if (flag.name().equalsIgnoreCase(args[i])) {
                  switch (flag) {
                     case NODELAY:
                        applyDelay = false;
                        break;
                     case NOCOOLDOWN:
                        applyCooldown = false;
                        break;
                     case IGNORECOOLDOWN:
                        checkCooldown = false;
                        break;
                     case IGNOREMONEY:
                        takeMoney = false;
                        break;
                     case IGNOREHUNGER:
                        takeHunger = false;
                  }
               }
            }
         }
      }

      return new RTP_PlayerInfo(applyDelay, applyCooldown, checkCooldown, takeMoney, takeHunger);
   }

   public List<String> tabComplete(CommandSender sendi, String[] args) {
      List<String> list = new ArrayList();
      if (args.length == 2) {
         for(Player p : Bukkit.getOnlinePlayers()) {
            if (p.getDisplayName().toLowerCase().startsWith(args[1].toLowerCase())) {
               list.add(p.getName());
            }
         }
      } else if (args.length == 3) {
         for(World w : Bukkit.getWorlds()) {
            if (w.getName().startsWith(args[2]) && !RTP.getInstance().getRTP().getDisabledWorlds().contains(w.getName())) {
               list.add(w.getName());
            }
         }
      } else if (args.length > 3) {
         for(RTP_PlayerInfo.RTP_PLAYERINFO_FLAG flag : RTP_PlayerInfo.RTP_PLAYERINFO_FLAG.values()) {
            if (flag.name().toLowerCase().startsWith(args[args.length - 1].toLowerCase())) {
               list.add(flag.name());
            }
         }
      }

      return list;
   }

   @NotNull
   public PermissionNode permission() {
      return PermissionNode.RTP_OTHER;
   }

   public void usage(CommandSender sendi, String label) {
      MessagesUsage.RTP_OTHER.send(sendi, label);
   }

   public String getHelp() {
      return MessagesHelp.PLAYER.get();
   }
}
