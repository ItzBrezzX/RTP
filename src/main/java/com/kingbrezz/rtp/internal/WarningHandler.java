package com.kingbrezz.rtp.internal;

import com.kingbrezz.rtp.RTP;
import java.util.HashMap;

public class WarningHandler {
   HashMap<WARNING, Long> lastWarning = new HashMap();

   public static void warn(WARNING type, String str) {
      warn(type, str, true);
   }

   public static void warn(WARNING type, String str, boolean auto_ignore) {
      WarningHandler handler = RTP.getInstance().getWarningHandler();
      if (auto_ignore) {
         Long lastTime = (Long)handler.lastWarning.getOrDefault(type, 0L);
         if (lastTime <= System.currentTimeMillis()) {
            RTP.getInstance().getLogger().info(str);
            lastTime = lastTime + System.currentTimeMillis() + 1800000L;
         }

         handler.lastWarning.put(type, lastTime);
      } else {
         RTP.getInstance().getLogger().warning(str);
      }

   }

   public static enum WARNING {
      USELOCATION_ENABLED_NO_LOCATION_AVAILABLE,
      NO_WORLD_TYPE_DECLARED;

      // $FF: synthetic method
      private static WARNING[] $values() {
         return new WARNING[]{USELOCATION_ENABLED_NO_LOCATION_AVAILABLE, NO_WORLD_TYPE_DECLARED};
      }
   }
}
