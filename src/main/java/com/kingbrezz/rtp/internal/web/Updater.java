package com.kingbrezz.rtp.internal.web;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.compat.AsyncHandler;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import org.bukkit.Bukkit;

public class Updater {
   public static String updatedVersion = RTP.getInstance().getDescription().getVersion();

   public Updater(RTP pl) {
      AsyncHandler.async(() -> {
         try {
            URLConnection con = (new URL(this.getUrl() + this.project())).openConnection();
            BufferedReader reader = new BufferedReader(new InputStreamReader(con.getInputStream()));
            updatedVersion = reader.readLine();
         } catch (Exception var4) {
            Bukkit.getConsoleSender().sendMessage("[RTP] Failed to check for an update on spigot");
            updatedVersion = pl.getDescription().getVersion();
         }

      });
   }

   private String getUrl() {
      return "https://api.spigotmc.org/legacy/update.php?resource=";
   }

   private String project() {
      return "36081";
   }
}
