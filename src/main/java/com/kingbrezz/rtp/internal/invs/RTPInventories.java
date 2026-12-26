package com.kingbrezz.rtp.internal.invs;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.internal.invs.enums.RTPInventory_Defaults;
import java.util.HashMap;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public class RTPInventories {
   private final HashMap<RTP_INV_SETTINGS, RTPInventory_Defaults> invs = new HashMap();

   public void load() {
      this.invs.clear();

      for(RTP_INV_SETTINGS type : RTP_INV_SETTINGS.values()) {
         type.load(type);
         this.invs.put(type, type.getInv());
      }

   }

   public void closeAll() {
      RTP main = RTP.getInstance();

      for(Player p : Bukkit.getOnlinePlayers()) {
         if (main.getPInfo().playerExists(p)) {
            main.getPInfo().clearInvs(p);
            p.closeInventory();
         }
      }

   }

   public RTPInventory_Defaults getInv(RTP_INV_SETTINGS type) {
      return (RTPInventory_Defaults)this.invs.get(type);
   }
}
