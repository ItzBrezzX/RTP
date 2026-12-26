package com.kingbrezz.rtp.internal.depends;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.internal.PermissionNode;
import com.kingbrezz.rtp.internal.file.FileOther;
import com.kingbrezz.rtp.internal.messages.MessagesCore;
import com.kingbrezz.rtp.internal.rtpinfo.worlds.WorldPlayer;
import net.milkbowl.vault.economy.Economy;
import net.milkbowl.vault.economy.EconomyResponse;
import org.bukkit.GameMode;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.RegisteredServiceProvider;

public class DepEconomy {
   private Economy e;
   private int hunger = 0;
   private boolean checked = false;

   public boolean charge(CommandSender sendi, WorldPlayer pWorld) {
      this.check(false);
      Player player = pWorld.getPlayer();
      boolean took_food = false;
      if (this.hunger != 0 && pWorld.getPlayerInfo().isTakeHunger() && !PermissionNode.BYPASS_HUNGER.check(player) && (player.getGameMode() == GameMode.SURVIVAL || player.getGameMode() == GameMode.ADVENTURE)) {
         boolean has_hunger = player.getFoodLevel() >= this.hunger;
         if (!has_hunger) {
            MessagesCore.FAILED_HUNGER.send(sendi);
            return false;
         }

         player.setFoodLevel(player.getFoodLevel() - this.hunger);
         took_food = true;
      }

      if (this.e != null && pWorld.getPrice() != 0 && pWorld.getPlayerInfo().isTakeMoney() && !PermissionNode.BYPASS_ECONOMY.check(player)) {
         try {
            EconomyResponse r = this.e.withdrawPlayer(player, (double)pWorld.getPrice());
            boolean passed_economy = r.transactionSuccess();
            if (!passed_economy) {
               MessagesCore.FAILED_PRICE.send(sendi, pWorld.getPrice());
               if (took_food) {
                  player.setFoodLevel(player.getFoodLevel() + this.hunger);
               }
            }

            return passed_economy;
         } catch (Exception e) {
            e.printStackTrace();
         }
      }

      return true;
   }

   public boolean hasBalance(WorldPlayer pWorld) {
      this.check(false);
      int price = pWorld.getPrice();
      if (this.e != null && price != 0 && !PermissionNode.BYPASS_ECONOMY.check(pWorld.getPlayer())) {
         try {
            return this.e.getBalance(pWorld.getPlayer()) >= (double)price;
         } catch (Exception e) {
            e.printStackTrace();
         }
      }

      return true;
   }

   public boolean hasHunger(WorldPlayer pWorld) {
      this.check(false);
      Player player = pWorld.getPlayer();
      if (this.hunger != 0 && !PermissionNode.BYPASS_HUNGER.check(player) && (player.getGameMode() == GameMode.SURVIVAL || player.getGameMode() == GameMode.ADVENTURE)) {
         return player.getFoodLevel() >= this.hunger;
      } else {
         return true;
      }
   }

   public void load() {
      this.check(true);
   }

   private void check(boolean force) {
      if (!this.checked || force) {
         this.registerEconomy();
      }

      if (RTP.getInstance().getFiles().getType(FileOther.FILETYPE.ECO).getBoolean("Hunger.Enabled")) {
         this.hunger = RTP.getInstance().getFiles().getType(FileOther.FILETYPE.ECO).getInt("Hunger.Honches");
      } else {
         this.hunger = 0;
      }

   }

   private void registerEconomy() {
      try {
         if (RTP.getInstance().getFiles().getType(FileOther.FILETYPE.ECO).getBoolean("Economy.Enabled") && RTP.getInstance().getServer().getPluginManager().isPluginEnabled("Vault")) {
            RegisteredServiceProvider<Economy> rsp = RTP.getInstance().getServer().getServicesManager().getRegistration(Economy.class);
            this.e = (Economy)rsp.getProvider();
         }
      } catch (NullPointerException var2) {
      }

      this.checked = true;
   }
}
