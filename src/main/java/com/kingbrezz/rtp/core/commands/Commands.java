package com.kingbrezz.rtp.core.commands;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.core.commands.types.CmdTeleport;
import com.kingbrezz.rtp.internal.PermissionNode;
import com.kingbrezz.rtp.internal.customEvents.RTP_CommandEvent;
import com.kingbrezz.rtp.internal.customEvents.RTP_CommandEvent_After;
import com.kingbrezz.rtp.internal.messages.MessagesCore;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.command.CommandSender;

public class Commands {
   private final RTP pl;
   public List<RTPCommand> commands = new ArrayList();

   public Commands(RTP pl) {
      this.pl = pl;
   }

   public void load() {
      this.commands.clear();

      for(RTPCommandType cmd : RTPCommandType.values()) {
         this.registerCommand(cmd.getCmd(), false);
      }

   }

   public void registerCommand(RTPCommand cmd, boolean forced) {
      if (!cmd.isDebugOnly() || this.pl.getSettings().isDebug() || forced) {
         this.commands.add(cmd);
      }

   }

   public void commandExecuted(CommandSender sendi, String label, String[] args) {
      if (PermissionNode.USE.check(sendi)) {
         if (args != null && args.length > 0) {
            for(RTPCommand cmd : this.commands) {
               if (cmd.getName().equalsIgnoreCase(args[0])) {
                  if (cmd.permission().check(sendi)) {
                     RTP_CommandEvent event = new RTP_CommandEvent(sendi, cmd);
                     Bukkit.getServer().getPluginManager().callEvent(event);
                     if (!event.isCancelled()) {
                        RTP.debug(sendi.getName() + " executed: /" + label + " " + String.join(" ", args));
                        cmd.execute(sendi, label, args);
                        Bukkit.getServer().getPluginManager().callEvent(new RTP_CommandEvent_After(sendi, cmd));
                     }
                  } else {
                     MessagesCore.NOPERMISSION.send(sendi, cmd);
                  }

                  return;
               }
            }

            MessagesCore.INVALID.send(sendi, label);
         } else {
            RTP_CommandEvent event = new RTP_CommandEvent(sendi, new CmdTeleport());
            Bukkit.getServer().getPluginManager().callEvent(event);
            if (!event.isCancelled()) {
               event.getCmd().execute(sendi, label, args);
            }
         }
      } else {
         MessagesCore.NOPERMISSION.send(sendi, PermissionNode.USE);
      }

   }

   public List<String> onTabComplete(CommandSender sendi, String[] args) {
      List<String> list = new ArrayList();
      if (args.length == 1) {
         for(RTPCommand cmd : this.commands) {
            if (cmd.getName().toLowerCase().startsWith(args[0].toLowerCase()) && cmd.permission().check(sendi)) {
               list.add(cmd.getName().toLowerCase());
            }
         }
      } else if (args.length > 1) {
         for(RTPCommand cmd : this.commands) {
            if (cmd.getName().equalsIgnoreCase(args[0]) && cmd.permission().check(sendi)) {
               List<String> _cmdlist = cmd.tabComplete(sendi, args);
               if (_cmdlist != null) {
                  list.addAll(_cmdlist);
               }
            }
         }
      }

      return list;
   }
}
