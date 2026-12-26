package com.kingbrezz.rtp;

import com.kingbrezz.rtp.compat.FoliaHandler;
import com.kingbrezz.rtp.core.PlayerInfo;
import com.kingbrezz.rtp.core.commands.Commands;
import com.kingbrezz.rtp.core.events.EventListener;
import com.kingbrezz.rtp.internal.Permissions;
import com.kingbrezz.rtp.internal.RTPLogger;
import com.kingbrezz.rtp.internal.WarningHandler;
import com.kingbrezz.rtp.internal.database.DatabaseHandler;
import com.kingbrezz.rtp.internal.depends.DepEconomy;
import com.kingbrezz.rtp.internal.depends.DepPlaceholderAPI;
import com.kingbrezz.rtp.internal.file.Files;
import com.kingbrezz.rtp.internal.invs.RTPInventories;
import com.kingbrezz.rtp.internal.messages.Message_RTP;
import com.kingbrezz.rtp.internal.messages.MessagesCore;
import com.kingbrezz.rtp.internal.player.playerdata.PlayerDataManager;
import com.kingbrezz.rtp.internal.rtpinfo.CooldownHandler;
import com.kingbrezz.rtp.internal.rtpinfo.QueueHandler;
import com.kingbrezz.rtp.internal.settings.Settings;
import com.kingbrezz.rtp.internal.web.Metrics;
import com.kingbrezz.rtp.internal.web.Updater;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.plugin.java.JavaPlugin;

public class RTP extends JavaPlugin {
   private final Permissions perms = new Permissions();
   private final DepEconomy eco = new DepEconomy();
   private final Commands cmd = new Commands(this);
   private final com.kingbrezz.rtp.core.rtp.RTP RTP = new com.kingbrezz.rtp.core.rtp.RTP();
   private final EventListener listener = new EventListener();
   private static RTP instance;
   private final Files files = new Files();
   private final RTPInventories invs = new RTPInventories();
   private final PlayerInfo pInfo = new PlayerInfo();
   private final PlayerDataManager playerDataManager = new PlayerDataManager();
   private final Settings settings = new Settings();
   private final CooldownHandler cooldowns = new CooldownHandler();
   private final QueueHandler queue = new QueueHandler();
   private final DatabaseHandler databaseHandler = new DatabaseHandler();
   private final WarningHandler warningHandler = new WarningHandler();
   private boolean PlaceholderAPI;
   private final RTPLogger rtpLogger = new RTPLogger();
   private final FoliaHandler foliaHandler = new FoliaHandler();

   public void onEnable() {
      instance = this;
      this.registerDependencies();
      this.loadAll();
      new Updater(this);
      new Metrics(this);
      this.listener.registerEvents(this);
      this.queue.registerEvents(this);

      try {
         (new DepPlaceholderAPI()).register();
      } catch (NoClassDefFoundError var2) {
      }

   }

   public void onDisable() {
      this.invs.closeAll();
      this.queue.unload();
      this.rtpLogger.unload();
   }

   private void registerDependencies() {
      this.PlaceholderAPI = Bukkit.getPluginManager().isPluginEnabled("PlaceholderAPI");
   }

   public boolean onCommand(CommandSender sendi, Command cmd, String label, String[] args) {
      try {
         this.cmd.commandExecuted(sendi, label, args);
      } catch (NullPointerException e) {
         e.printStackTrace();
         Message_RTP.sms(sendi, "&cERROR &7Seems like your Administrator did not update their language file!");
      }

      return true;
   }

   public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
      return this.cmd.onTabComplete(sender, args);
   }

   public void reload(CommandSender sendi) {
      this.invs.closeAll();
      this.loadAll();
      MessagesCore.RELOAD.send(sendi);
   }

   private void loadAll() {
      this.foliaHandler.load();
      this.playerDataManager.clear();
      this.files.loadAll();
      this.settings.load();
      this.cooldowns.load();
      this.databaseHandler.load();
      this.rtpLogger.setup(this);
      this.invs.load();
      this.RTP.load();
      this.cmd.load();
      this.listener.load();
      this.eco.load();
      this.perms.register();
      this.queue.load();
   }

   public static void debug(String str) {
      getInstance().getLogger().info(str);
   }

   public Permissions getPerms() {
      return this.perms;
   }

   public DepEconomy getEco() {
      return this.eco;
   }

   public Commands getCmd() {
      return this.cmd;
   }

   public com.kingbrezz.rtp.core.rtp.RTP getRTP() {
      return this.RTP;
   }

   public static RTP getInstance() {
      return instance;
   }

   public Files getFiles() {
      return this.files;
   }

   public RTPInventories getInvs() {
      return this.invs;
   }

   public PlayerInfo getPInfo() {
      return this.pInfo;
   }

   public PlayerDataManager getPlayerDataManager() {
      return this.playerDataManager;
   }

   public Settings getSettings() {
      return this.settings;
   }

   public CooldownHandler getCooldowns() {
      return this.cooldowns;
   }

   public QueueHandler getQueue() {
      return this.queue;
   }

   public DatabaseHandler getDatabaseHandler() {
      return this.databaseHandler;
   }

   public WarningHandler getWarningHandler() {
      return this.warningHandler;
   }

   public boolean isPlaceholderAPI() {
      return this.PlaceholderAPI;
   }

   public RTPLogger getRtpLogger() {
      return this.rtpLogger;
   }

   public FoliaHandler getFoliaHandler() {
      return this.foliaHandler;
   }
}
