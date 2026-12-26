package com.kingbrezz.rtp.internal.invs;

import com.kingbrezz.rtp.internal.invs.enums.RTPInventory;
import com.kingbrezz.rtp.internal.invs.types.RTPInvBlacklist;
import com.kingbrezz.rtp.internal.invs.types.RTPInvCoordinates;
import com.kingbrezz.rtp.internal.invs.types.RTPInvMain;
import com.kingbrezz.rtp.internal.invs.types.RTPInvWorlds;

public enum RTP_INV_SETTINGS {
   MAIN(new RTPInvMain(), false),
   BLACKLIST(new RTPInvBlacklist(), true),
   COORDINATES(new RTPInvCoordinates(), true),
   WORLDS(new RTPInvWorlds(), false);

   private RTPInventory inv;
   private boolean showInMain;

   private RTP_INV_SETTINGS(RTPInventory inv, boolean showInMain) {
      this.inv = inv;
      this.showInMain = showInMain;
   }

   public RTPInventory getInv() {
      return this.inv;
   }

   public Boolean getShowMain() {
      return this.showInMain;
   }

   void load(RTP_INV_SETTINGS type) {
      this.inv.load(type);
   }

   // $FF: synthetic method
   private static RTP_INV_SETTINGS[] $values() {
      return new RTP_INV_SETTINGS[]{MAIN, BLACKLIST, COORDINATES, WORLDS};
   }
}
