package com.kingbrezz.rtp.core.commands.types;

import com.kingbrezz.rtp.compat.AsyncHandler;
import com.kingbrezz.rtp.core.commands.RTPCommand;
import com.kingbrezz.rtp.core.rtp.RTPSetupInformation;
import com.kingbrezz.rtp.internal.PermissionNode;
import com.kingbrezz.rtp.internal.helpers.HelperRTP;
import com.kingbrezz.rtp.internal.messages.Message;
import com.kingbrezz.rtp.internal.messages.Message_RTP;
import com.kingbrezz.rtp.internal.rtpinfo.QueueData;
import com.kingbrezz.rtp.internal.rtpinfo.QueueHandler;
import com.kingbrezz.rtp.internal.rtpinfo.worlds.WorldPlayer;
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
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class CmdQueue implements RTPCommand {
   public String getName() {
      return "queue";
   }

   public void execute(CommandSender sendi, String label, String[] args) {
      Player p = (Player)sendi;
      World world = args.length > 1 ? Bukkit.getWorld(args[1]) : null;
      AsyncHandler.async(() -> {
         if (world != null) {
            sendInfo(sendi, queueGetWorld(p, world), label, args);
         } else {
            this.queueWorlds(p, label, args);
         }

      });
   }

   public static void sendInfo(CommandSender sendi, List<String> list, String label, String[] args) {
      boolean upload = Arrays.asList(args).contains("_UPLOAD_");
      list.add(0, "&e&m-----&6 RTP &8| Queue &e&m-----");
      list.forEach((str) -> list.set(list.indexOf(str), Message.color(str)));
      String cmd = "/" + label + " " + String.join(" ", args);
      if (!upload) {
         sendi.sendMessage((String[])list.toArray(new String[0]));
         if (sendi instanceof Player) {
            TextComponent component = new TextComponent(Message.color("&7- &7Click to upload command log to &flogs.example.com"));
            component.setClickEvent(new ClickEvent(Action.SUGGEST_COMMAND, cmd + " _UPLOAD_"));
            component.setHoverEvent(new HoverEvent(net.md_5.bungee.api.chat.HoverEvent.Action.SHOW_TEXT, (new ComponentBuilder(Message.color("&6Suggested command&f: &7/rtp " + String.join(" ", args) + " _UPLOAD_"))).create()));
            ((Player)sendi).spigot().sendMessage(component);
         } else {
            sendi.sendMessage("Execute `" + cmd + " _UPLOAD_` to upload command log to https://logs.example.com");
         }
      } else {
         list.add(0, "Command: " + cmd);
         list.forEach((str) -> list.set(list.indexOf(str), ChatColor.stripColor(str)));
         CompletableFuture.runAsync(() -> {
            String key = LogUploader.post(list);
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

   private void queueWorlds(Player p, String label, String[] args) {
      List<String> info = new ArrayList();
      int locs = 0;

      for(World w : Bukkit.getWorlds()) {
         List<String> list = queueGetWorld(p, w);
         info.addAll(list);
         locs += list.size();
      }

      info.add("&eTotal of &a%amount% &egenerated locations".replace("%amount%", String.valueOf(locs)));
      sendInfo(p, info, label, args);
   }

   private static List<String> queueGetWorld(Player player, World world) {
      List<String> info = new ArrayList();
      info.add("&eWorld: &6" + world.getName());
      RTPSetupInformation setup_info = new RTPSetupInformation(HelperRTP.getActualWorld(player, world), player, player, true);
      WorldPlayer pWorld = HelperRTP.getPlayerWorld(setup_info);

      for(QueueData queue : QueueHandler.getApplicableAsync(pWorld)) {
         String str = "&8- &7x= &b%x, &7z= &b%z";
         Location loc = queue.getLocation();
         str = str.replace("%x", String.valueOf(loc.getBlockX())).replace("%z", String.valueOf(loc.getBlockZ()));
         info.add(str);
      }

      return info;
   }

   public List<String> tabComplete(CommandSender sendi, String[] args) {
      List<String> info = new ArrayList();
      if (args.length == 2) {
         for(World world : Bukkit.getWorlds()) {
            if (world.getName().startsWith(args[1])) {
               info.add(world.getName());
            }
         }
      }

      return info;
   }

   @NotNull
   public PermissionNode permission() {
      return PermissionNode.ADMIN;
   }
}
