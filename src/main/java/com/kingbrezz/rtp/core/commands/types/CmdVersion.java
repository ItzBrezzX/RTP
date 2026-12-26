package com.kingbrezz.rtp.core.commands.types;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.core.commands.RTPCommand;
import com.kingbrezz.rtp.core.commands.RTPCommandHelpable;
import com.kingbrezz.rtp.internal.PermissionNode;
import com.kingbrezz.rtp.internal.messages.Message_RTP;
import com.kingbrezz.rtp.internal.messages.MessagesHelp;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class CmdVersion implements RTPCommand, RTPCommandHelpable {
   public String getName() {
      return "version";
   }

   public void execute(CommandSender sendi, String label, String[] args) {
      Message_RTP.sms(sendi, "&aVersion #&e" + RTP.getInstance().getDescription().getVersion());
   }

   public List<String> tabComplete(CommandSender sendi, String[] args) {
      return null;
   }

   @NotNull
   public PermissionNode permission() {
      return PermissionNode.VERSION;
   }

   public String getHelp() {
      return MessagesHelp.VERSION.get();
   }
}
