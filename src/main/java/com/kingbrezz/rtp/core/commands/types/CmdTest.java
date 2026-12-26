package com.kingbrezz.rtp.core.commands.types;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.core.commands.RTPCommand;
import com.kingbrezz.rtp.core.commands.RTPCommandHelpable;
import com.kingbrezz.rtp.core.rtp.RTPSetupInformation;
import com.kingbrezz.rtp.core.rtp.RTP_TYPE;
import com.kingbrezz.rtp.internal.PermissionNode;
import com.kingbrezz.rtp.internal.helpers.HelperRTP;
import com.kingbrezz.rtp.internal.messages.MessagesHelp;
import java.util.List;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class CmdTest implements RTPCommand, RTPCommandHelpable {
   public String getName() {
      return "test";
   }

   public void execute(CommandSender sendi, String label, String[] args) {
      if (sendi instanceof Player) {
         Player p = (Player)sendi;
         RTP.getInstance().getRTP().getTeleport().afterTeleport(p, p.getLocation(), HelperRTP.getPlayerWorld(new RTPSetupInformation(p.getWorld(), p, p, false)), 0, p.getLocation(), RTP_TYPE.TEST);
      } else {
         sendi.sendMessage("Console is not able to execute this command! Try '/rtp help'");
      }

   }

   public List<String> tabComplete(CommandSender sendi, String[] args) {
      return null;
   }

   @NotNull
   public PermissionNode permission() {
      return PermissionNode.ADMIN;
   }

   public String getHelp() {
      return MessagesHelp.TEST.get();
   }

   public boolean isDebugOnly() {
      return true;
   }
}
