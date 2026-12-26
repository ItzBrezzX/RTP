package com.kingbrezz.rtp.internal.rtpinfo.worlds;

import com.kingbrezz.rtp.core.rtp.RTP_SHAPE;
import java.util.List;
import lombok.NonNull;
import org.bukkit.World;
import org.jetbrains.annotations.Nullable;

public interface RTPWorld {
   boolean getUseWorldborder();

   int getCenterX();

   int getCenterZ();

   int getMaxRadius();

   int getMinRadius();

   int getPrice();

   List<String> getBiomes();

   @NonNull World getWorld();

   RTP_SHAPE getShape();

   int getMinY();

   int getMaxY();

   @Nullable
   default String getID() {
      return null;
   }

   long getCooldown();

   boolean getRTPOnDeath();
}
