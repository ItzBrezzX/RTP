package com.kingbrezz.rtp.internal.rtpinfo;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.compat.AsyncHandler;
import com.kingbrezz.rtp.core.commands.RTP_SETUP_TYPE;
import com.kingbrezz.rtp.internal.database.DatabaseHandler;
import com.kingbrezz.rtp.internal.helpers.HelperRTP;
import com.kingbrezz.rtp.internal.rtpinfo.worlds.RTPWorld;
import com.kingbrezz.rtp.internal.rtpinfo.worlds.WorldCustom;
import com.kingbrezz.rtp.lib.folialib.wrapper.task.WrappedTask;
import com.kingbrezz.rtp.lib.paperlib.PaperLib;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.jetbrains.annotations.Nullable;

public class QueueGenerator {
   boolean loaded = false;
   public static final int queueMax = 32;
   public static final int queueMin = 2;
   private final int queueMaxAttempts = 50;
   boolean generating;
   private WrappedTask task;

   public void unload() {
      if (this.task != null) {
         this.task.cancel();
      }

   }

   public void load() {
      this.unload();
      this.loaded = false;
      this.generate((RTPWorld)null);
   }

   void generate(@Nullable RTPWorld rtpWorld) {
      if (QueueHandler.isEnabled()) {
         AsyncHandler.asyncLater(() -> {
            if (!DatabaseHandler.getQueue().isLoaded()) {
               this.generate(rtpWorld);
            } else {
               this.loaded = true;
               RTP.debug("Attempting to queue up some more safe locations...");
               this.queueGenerator(new ReQueueData(rtpWorld, 32, 2, 0, "noone", 0));
            }
         }, 10L);
      }
   }

   private void queueGenerator(ReQueueData data) {
      this.generating = true;
      this.task = AsyncHandler.asyncLater(() -> {
         if (data.rtpWorld != null) {
            List<QueueData> applicable = QueueHandler.getApplicableAsync(data.rtpWorld);
            String type = "rtp_" + (data.rtpWorld.getID() != null ? data.rtpWorld.getID() : data.rtpWorld.getWorld().getName());
            int newCount = data.lastType.equalsIgnoreCase(type) ? data.lastCount : applicable.size();
            int attempt = data.lastType.equalsIgnoreCase(type) ? data.attempts + 1 : 0;
            if (newCount < 2 && applicable.size() < 32) {
               if (attempt > 50) {
                  RTP.debug("Max attempts to create a Queue reached for " + type + " (amount: " + applicable.size() + ")");
                  return;
               }

               this.addQueue(data.rtpWorld, type, new ReQueueData(data.rtpWorld, 32, 2, newCount, type, attempt));
               return;
            }

            if (data.lastType.equalsIgnoreCase(type)) {
               RTP.debug("Queue max reached for " + type + " (amount: " + applicable.size() + ") lastCount: " + data.lastCount);
            }
         }

         for(RTP_SETUP_TYPE setup : RTP_SETUP_TYPE.values()) {
            HashMap<String, RTPWorld> map = getFromSetup(setup);
            if (map != null) {
               for(Map.Entry<String, RTPWorld> rtpWorldEntry : map.entrySet()) {
                  RTPWorld world = (RTPWorld)rtpWorldEntry.getValue();
                  String type = getId(setup, (String)rtpWorldEntry.getKey());
                  List<QueueData> applicable = QueueHandler.getApplicableAsync(world);
                  int newCount = data.lastType.equalsIgnoreCase(type) ? data.lastCount : applicable.size();
                  int attempt = data.lastType.equalsIgnoreCase(type) ? data.attempts + 1 : 0;
                  if (newCount < 2 && applicable.size() < 32) {
                     if (attempt <= 50) {
                        this.addQueue(world, type, new ReQueueData((RTPWorld)null, 32, 2, newCount, type, attempt));
                        return;
                     }

                     RTP.debug("Max attempts to create a Queue reached for " + type + " (amount: " + applicable.size() + ")");
                  } else if (data.lastType.equalsIgnoreCase(type)) {
                     RTP.debug("Max queue reached for " + type + " (amount: " + applicable.size() + ") lastCount: " + data.lastCount);
                  }
               }
            }
         }

         this.generating = false;
         RTP.debug("Queueing paused, max queue limit reached!");
      }, 20L);
   }

   private static HashMap<String, RTPWorld> getFromSetup(RTP_SETUP_TYPE type) {
      switch (type) {
         case LOCATION:
            return RTP.getInstance().getRTP().getRTPworldLocations();
         case CUSTOM_WORLD:
            return RTP.getInstance().getRTP().getRTPcustomWorld();
         case DEFAULT:
            HashMap<String, RTPWorld> list = new HashMap();
            com.kingbrezz.rtp.core.rtp.RTP rtp = RTP.getInstance().getRTP();

            for(World world : Bukkit.getWorlds()) {
               if (!rtp.getDisabledWorlds().contains(world.getName()) && !rtp.getRTPcustomWorld().containsKey(world.getName())) {
                  list.put(world.getName(), new WorldCustom(world, rtp.getRTPdefaultWorld()));
               }
            }

            return list;
         default:
            return null;
      }
   }

   private static String getId(RTP_SETUP_TYPE type, String id) {
      switch (type) {
         case LOCATION:
            return "location_" + id;
         case CUSTOM_WORLD:
            return "custom_" + id;
         case DEFAULT:
            return "default_" + id;
         default:
            return "unknown_" + id;
      }
   }

   private void addQueue(RTPWorld rtpWorld, String id, ReQueueData reQueueData) {
      Location loc = RandomLocation.generateLocation(rtpWorld);
      if (loc != null) {
         AsyncHandler.sync(() -> PaperLib.getChunkAtAsync(loc).thenAccept((v) -> {
               Location safeLoc = RandomLocation.getSafeLocation(HelperRTP.getWorldType(rtpWorld.getWorld()), loc.getWorld(), loc, rtpWorld.getMinY(), rtpWorld.getMaxY(), rtpWorld.getBiomes());
               if (safeLoc != null) {
                  AsyncHandler.async(() -> {
                     QueueData data = DatabaseHandler.getQueue().addQueue(safeLoc);
                     if (data != null) {
                        String _x = String.valueOf(data.getLocation().getBlockX());
                        String _y = String.valueOf(data.getLocation().getBlockY());
                        String _z = String.valueOf(data.getLocation().getBlockZ());
                        String _world = data.getLocation().getWorld().getName();
                        RTP.debug("Queue position generated: id= " + id + ", database_ID= " + data.database_id + ", location= x: " + _x + ", y: " + _y + ", z: " + _z + ", world: " + _world);
                     } else {
                        RTP.debug("Database error occurred for a queue when trying to save: " + safeLoc);
                     }

                     this.queueGenerator(reQueueData);
                  });
               } else {
                  this.queueGenerator(reQueueData);
               }

            }));
      } else {
         RTP.debug("Queue position wasn't able to generate a location!");
         this.queueGenerator(reQueueData);
      }

   }

   static class ReQueueData {
      RTPWorld rtpWorld;
      int queueMax;
      int queueMin;
      int lastCount;
      int attempts;
      String lastType;

      ReQueueData(RTPWorld rtpWorld, int queueMax, int queueMin, int lastCount, String lastType, int attempts) {
         this.rtpWorld = rtpWorld;
         this.queueMax = queueMax;
         this.queueMin = queueMin;
         this.lastCount = lastCount;
         this.lastType = lastType;
         this.attempts = attempts;
      }
   }
}
