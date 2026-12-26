package com.kingbrezz.rtp.internal.file;

import com.kingbrezz.rtp.RTP;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;

public class FileOther {
   List<FILETYPE> types = new ArrayList();

   void load() {
      this.types.clear();

      for(FILETYPE type : FileOther.FILETYPE.values()) {
         type.load();
         this.types.add(type);
      }

   }

   public static enum FILETYPE implements FileData {
      CONFIG("config"),
      ECO("economy"),
      SIGNS("signs"),
      EFFECTS("effects"),
      LOCATIONS("locations"),
      PLACEHOLDERS("placeholders");

      private final String fileName;
      private final YamlConfiguration config = new YamlConfiguration();
      private final File file;

      private FILETYPE(String str) {
         this.fileName = str + ".yml";
         this.file = new File(this.plugin().getDataFolder(), this.fileName);
      }

      public Plugin plugin() {
         return RTP.getInstance();
      }

      public YamlConfiguration getConfig() {
         return this.config;
      }

      public File getFile() {
         return this.file;
      }

      public String fileName() {
         return this.fileName;
      }

      // $FF: synthetic method
      private static FILETYPE[] $values() {
         return new FILETYPE[]{CONFIG, ECO, SIGNS, EFFECTS, LOCATIONS, PLACEHOLDERS};
      }
   }
}
