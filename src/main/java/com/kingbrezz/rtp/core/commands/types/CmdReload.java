package com.kingbrezz.rtp.core.commands.types;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.core.commands.RTPCommand;
import com.kingbrezz.rtp.core.commands.RTPCommandHelpable;
import com.kingbrezz.rtp.internal.PermissionNode;
import com.kingbrezz.rtp.internal.messages.MessagesHelp;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.jetbrains.annotations.NotNull;

public class CmdReload implements RTPCommand, RTPCommandHelpable {
   public String getName() {
      return "reload";
   }

   public void execute(CommandSender sendi, String label, String[] args) {
      RTP.getInstance().reload(sendi);
   }

   public List<String> tabComplete(CommandSender sendi, String[] args) {
      return null;
   }

   @NotNull
   public PermissionNode permission() {
      return PermissionNode.RELOAD;
   }

   public String getHelp() {
      return MessagesHelp.RELOAD.get();
   }
}
