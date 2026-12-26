package com.kingbrezz.rtp.core.events;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.compat.AsyncHandler;
import com.kingbrezz.rtp.lib.folialib.wrapper.task.WrappedTask;
import org.bukkit.event.world.WorldLoadEvent;

public class WorldLoad {
   WrappedTask loader;

   void load(WorldLoadEvent e) {
      if (this.loader != null) {
         this.loader.cancel();
      }

      this.loader = AsyncHandler.syncLater(() -> {
         RTP.debug("New world `" + e.getWorld().getName() + "` detected! Reloaded Databases!");
         RTP.getInstance().getDatabaseHandler().load();
      }, 100L);
   }
}
