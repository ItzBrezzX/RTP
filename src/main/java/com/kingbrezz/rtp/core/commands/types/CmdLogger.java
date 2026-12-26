package com.kingbrezz.rtp.core.commands.types;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.core.commands.RTPCommand;
import com.kingbrezz.rtp.internal.PermissionNode;
import com.kingbrezz.rtp.internal.messages.Message;
import com.kingbrezz.rtp.internal.messages.Message_RTP;
import com.kingbrezz.rtp.internal.web.LogUploader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import net.md_5.bungee.api.chat.ClickEvent;
import net.md_5.bungee.api.chat.ComponentBuilder;
import net.md_5.bungee.api.chat.HoverEvent;
import net.md_5.bungee.api.chat.TextComponent;
import net.md_5.bungee.api.chat.ClickEvent.Action;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class CmdLogger implements RTPCommand {
   public String getName() {
      return "logger";
   }

   public void execute(CommandSender sendi, String label, String[] args) {
      this.get(sendi, label, args, args.length >= 2 && args[args.length - 1].equalsIgnoreCase("_UPLOAD_"));
   }

   private void get(CommandSender sendi, String label, String[] args, boolean upload) {
      String cmd = "/" + label + " " + String.join(" ", args);
      if (!upload) {
         if (sendi instanceof Player) {
            TextComponent component = new TextComponent(Message.color("&7- &7Click to upload log to &flogs.example.com"));
            component.setClickEvent(new ClickEvent(Action.SUGGEST_COMMAND, cmd + " _UPLOAD_"));
            component.setHoverEvent(new HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT, (new ComponentBuilder(Message.color("&6Suggested command&f: &7/rtp " + String.join(" ", args) + " _UPLOAD_"))).create()));
            ((Player)sendi).spigot().sendMessage(component);
         } else {
            sendi.sendMessage("Execute `" + cmd + " _UPLOAD_` to upload log to https://logs.example.com");
         }
      } else {
         CompletableFuture.runAsync(() -> {
            String key = LogUploader.post(RTP.getInstance().getRtpLogger().getFile());
            if (key == null) {
               Message.sms((CommandSender)sendi, (List)(new ArrayList(Collections.singletonList("&cAn error occured attempting to upload log!"))), (Object)null);
            } else {
               try {
                  JSONObject json = (JSONObject)(new JSONParser()).parse(key);
                  Message.sms((CommandSender)sendi, (List)Arrays.asList(" ", Message.getPrefix(Message_RTP.msg) + "&aLog uploaded! &fView&7: &6https://logs.example.com/" + json.get("key")), (Object)null);
               } catch (ParseException e) {
                  throw new RuntimeException(e);
               }
            }

         });
      }

   }

   public List<String> tabComplete(CommandSender sendi, String[] args) {
      return null;
   }

   @NotNull
   public PermissionNode permission() {
      return PermissionNode.ADMIN;
   }

   public void usage(CommandSender sendi, String label) {
   }
}
