package com.kingbrezz.rtp.internal.settings;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.internal.depends.regionPlugins.REGIONPLUGINS;
import com.kingbrezz.rtp.internal.file.FileOther;
import java.util.logging.Level;
import org.bukkit.Bukkit;

public class SoftDepends {
   void load() {
      for(REGIONPLUGINS plugin : REGIONPLUGINS.values()) {
         this.registerPlugin(plugin);
      }

   }

   public void registerPlugin(REGIONPLUGINS pl) {
      FileOther.FILETYPE config = RTP.getInstance().getFiles().getType(FileOther.FILETYPE.CONFIG);
      String pre = "Settings.Respect.";
      pl.getPlugin().setRespecting(config.getBoolean(pre + pl.getSetting_name()));
      if (pl.getPlugin().isRespecting()) {
         pl.getPlugin().setEnabled(Bukkit.getPluginManager().isPluginEnabled(pl.getPluginyml_name()));
      }

      if (pl.getPlugin().isRespecting()) {
         this.debug("Respecting `" + pl.getSetting_name() + "` was " + (pl.getPlugin().enabled ? "SUCCESSFULLY" : "NOT") + " registered");
      }

   }

   private void debug(String str) {
      if (RTP.getInstance().getSettings().isDebug()) {
         RTP.getInstance().getLogger().log(Level.INFO, str);
      }

   }

   public static class RegionPlugin {
      private boolean respecting;
      private boolean enabled;

      public boolean isRespecting() {
         return this.respecting;
      }

      public void setRespecting(boolean respecting) {
         this.respecting = respecting;
      }

      public boolean isEnabled() {
         return this.enabled;
      }

      public void setEnabled(boolean enabled) {
         this.enabled = enabled;
      }
   }
}
