package com.kingbrezz.rtp.core.commands.types;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.core.commands.RTPCommand;
import com.kingbrezz.rtp.core.commands.RTPCommandHelpable;
import com.kingbrezz.rtp.internal.PermissionNode;
import com.kingbrezz.rtp.internal.invs.RTP_INV_SETTINGS;
import com.kingbrezz.rtp.internal.messages.Message_RTP;
import com.kingbrezz.rtp.internal.messages.MessagesHelp;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class CmdSettings implements RTPCommand, RTPCommandHelpable {
   public String getName() {
      return "settings";
   }

   public void execute(CommandSender sendi, String label, String[] args) {
      if (sendi instanceof Player) {
         RTP.getInstance().getInvs().getInv(RTP_INV_SETTINGS.MAIN).show((Player)sendi);
      } else {
         Message_RTP.sms(sendi, "Must be a player to use this command! Try '/" + label + " help'");
      }

   }

   public List<String> tabComplete(CommandSender sendi, String[] args) {
      return null;
   }

   @NotNull
   public PermissionNode permission() {
      return PermissionNode.SETTINGS;
   }

   public String getHelp() {
      return MessagesHelp.SETTINGS.get();
   }
}
