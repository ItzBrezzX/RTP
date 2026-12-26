package com.kingbrezz.rtp.internal.invs.types;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.internal.invs.RTP_INV_SETTINGS;
import com.kingbrezz.rtp.internal.invs.enums.RTPInventory;
import com.kingbrezz.rtp.internal.invs.enums.RTP_INV_ITEMS;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class RTPInvCoordinates extends RTPInventory {
   public void show(Player p) {
      if (RTP.getInstance().getPInfo().getInvWorld().get(p) == null) {
         RTP.getInstance().getPInfo().setNextInv(p, this.type);
         RTP.getInstance().getInvs().getInv(RTP_INV_SETTINGS.WORLDS).show(p);
      } else {
         int slots = (RTP_COORDINATES_SETTINGS.values().length - RTP_COORDINATES_SETTINGS.values().length % 9 + 1) * 9;
         if (slots < 54) {
            slots += 9;
         }

         Inventory inv = this.createInv(slots, "Settings: &lCoordinates");
         int index = 0;

         for(RTP_COORDINATES_SETTINGS set : RTP_COORDINATES_SETTINGS.values()) {
            ItemStack _item = this.createItem(RTP_INV_ITEMS.NORMAL.item, RTP_INV_ITEMS.NORMAL.amt, "&a&l" + set.getInfo()[1], (List)null);
            inv.setItem(index, _item);
            ++index;
         }

         ItemStack _item = this.createItem(RTP_INV_ITEMS.BACK.item, RTP_INV_ITEMS.BACK.amt, RTP_INV_ITEMS.BACK.name, (List)null);
         inv.setItem(inv.getSize() - 9 + RTP_INV_ITEMS.BACK.slot, _item);
         p.openInventory(inv);
         this.cacheInv(p, inv, this.type);
      }
   }

   public void clickEvent(InventoryClickEvent e) {
      int slot = e.getSlot();

      for(RTP_COORDINATES_SETTINGS var10000 : RTP_COORDINATES_SETTINGS.values()) {
         ;
      }

      for(RTP_INV_ITEMS type : RTP_INV_ITEMS.values()) {
         if (type.slot != -1) {
            switch (type) {
               case BACK:
                  if (slot == e.getInventory().getSize() - 9 + type.slot) {
                     RTP.getInstance().getInvs().getInv(RTP_INV_SETTINGS.MAIN).show((Player)e.getWhoClicked());
                  }
            }
         }
      }

   }
}
