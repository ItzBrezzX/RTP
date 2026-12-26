package com.kingbrezz.rtp.core.commands.types;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.core.commands.RTPCommand;
import com.kingbrezz.rtp.core.commands.RTPCommandHelpable;
import com.kingbrezz.rtp.internal.PermissionNode;
import com.kingbrezz.rtp.internal.messages.Message_RTP;
import com.kingbrezz.rtp.internal.messages.MessagesHelp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class CmdHelp implements RTPCommand, RTPCommandHelpable {
   public String getName() {
      return "help";
   }

   public void execute(CommandSender sendi, String label, String[] args) {
      List<String> list = new ArrayList();
      list.add(MessagesHelp.PREFIX.get());
      list.add(MessagesHelp.MAIN.get());

      for(RTPCommand cmd : RTP.getInstance().getCmd().commands) {
         if (cmd.permission().check(sendi) && cmd instanceof RTPCommandHelpable) {
            String help = ((RTPCommandHelpable)cmd).getHelp();
            list.add(help);
         }
      }

      Message_RTP.sms(sendi, list, Collections.singletonList(label));
   }

   public List<String> tabComplete(CommandSender sendi, String[] args) {
      return null;
   }

   @NotNull
   public PermissionNode permission() {
      return PermissionNode.USE;
   }

   public String getHelp() {
      return MessagesHelp.HELP.get();
   }
}
