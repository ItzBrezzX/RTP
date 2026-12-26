package com.kingbrezz.rtp.internal.invs.types;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.internal.invs.RTP_INV_SETTINGS;
import com.kingbrezz.rtp.internal.invs.enums.RTPInventory;
import com.kingbrezz.rtp.internal.invs.enums.RTP_INV_ITEMS;
import java.util.List;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

public class RTPInvWorlds extends RTPInventory {
   public void show(Player p) {
      int slots = (Bukkit.getWorlds().size() - Bukkit.getWorlds().size() % 9 + 1) * 9;
      if (slots < 54) {
         slots += 9;
      }

      Inventory inv = this.createInv(slots, "&lSelect a world to edit!");
      int _index = 0;

      for(World world : Bukkit.getWorlds()) {
         if (_index > 45) {
            break;
         }

         ItemStack _item = this.createItem(RTP_INV_ITEMS.NORMAL.item, RTP_INV_ITEMS.NORMAL.amt, world.getName(), (List)null);
         inv.setItem(_index, _item);
         ++_index;
      }

      ItemStack _item = this.createItem(RTP_INV_ITEMS.BACK.item, RTP_INV_ITEMS.BACK.amt, RTP_INV_ITEMS.BACK.name, (List)null);
      inv.setItem(inv.getSize() - 9 + RTP_INV_ITEMS.BACK.slot, _item);
      p.openInventory(inv);
      this.cacheInv(p, inv, this.type);
   }

   public void clickEvent(InventoryClickEvent e) {
      Player p = (Player)e.getWhoClicked();
      int slot = e.getSlot();

      for(RTP_INV_ITEMS type : RTP_INV_ITEMS.values()) {
         if (type.slot != -1) {
            switch (type) {
               case BACK:
                  if (slot == e.getInventory().getSize() - 9 + type.slot) {
                     RTP.getInstance().getInvs().getInv(RTP_INV_SETTINGS.MAIN).show(p);
                     return;
                  }
            }
         }
      }

      int _index = 0;

      for(World world : Bukkit.getWorlds()) {
         if (_index == slot) {
            RTP.getInstance().getPInfo().setInvWorld(p, world);
            RTP.getInstance().getInvs().getInv((RTP_INV_SETTINGS)RTP.getInstance().getPInfo().getInvNextInv().get(p)).show(p);
         }

         ++_index;
      }

   }
}
