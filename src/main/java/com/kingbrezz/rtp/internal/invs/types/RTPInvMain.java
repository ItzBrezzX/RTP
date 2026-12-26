package com.kingbrezz.rtp.internal.invs.types;

import com.kingbrezz.rtp.internal.invs.RTP_INV_SETTINGS;
import com.kingbrezz.rtp.internal.invs.enums.RTPInventory;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class RTPInvMain extends RTPInventory {
   public void show(Player p) {
      Inventory inv = this.createInv(9, "&lSettings");
      int _index = 0;

      for(RTP_INV_SETTINGS type : RTP_INV_SETTINGS.values()) {
         if (type.getShowMain()) {
            String _name = type.name();
            _name = _name.substring(0, 1).toUpperCase() + _name.substring(1).toLowerCase();
            ItemStack _item = this.createItem("paper", 1, _name, (List)null);
            inv.setItem(_index, _item);
            ++_index;
         }
      }

      p.openInventory(inv);
      this.cacheInv(p, inv, this.type);
   }

   public void clickEvent(InventoryClickEvent event) {
      Player p = (Player)event.getWhoClicked();
      int slot = event.getSlot();
      int _index = 0;

      for(RTP_INV_SETTINGS type : RTP_INV_SETTINGS.values()) {
         if (type.getShowMain()) {
            if (_index == slot) {
               type.getInv().show(p);
               return;
            }

            ++_index;
         }
      }

   }
}
