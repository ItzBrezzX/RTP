package com.kingbrezz.rtp.internal.rtpinfo;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.internal.rtpinfo.worlds.RTPWorld;
import com.kingbrezz.rtp.internal.rtpinfo.worlds.WORLD_TYPE;
import com.kingbrezz.rtp.lib.paperlib.PaperLib;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.ChunkSnapshot;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Biome;
import org.bukkit.block.Block;

public class RandomLocation {
   public static Location generateLocation(RTPWorld rtpWorld) {
      Location loc;
      switch (rtpWorld.getShape()) {
         case CIRCLE:
            loc = generateRound(rtpWorld);
            break;
         case SQUARE:
         default:
            loc = generateSquare(rtpWorld);
      }

      return loc;
   }

   private static Location generateSquare(RTPWorld rtpWorld) {
      int min = rtpWorld.getMinRadius();
      int max = rtpWorld.getMaxRadius() - min;
      int quadrant = (new Random()).nextInt(4);

      int x;
      int z;
      try {
         switch (quadrant) {
            case 0:
               x = (new Random()).nextInt(max) + min;
               z = (new Random()).nextInt(max) + min;
               break;
            case 1:
               x = -(new Random()).nextInt(max) - min;
               z = -((new Random()).nextInt(max) + min);
               break;
            case 2:
               x = -(new Random()).nextInt(max) - min;
               z = (new Random()).nextInt(max) + min;
               break;
            default:
               x = (new Random()).nextInt(max) + min;
               z = -((new Random()).nextInt(max) + min);
         }
      } catch (IllegalArgumentException e) {
         e.printStackTrace();
         RTP.getInstance().getLogger().warning("A bounding location was negative! Please check your config only has positive x/z for max/min radius!");
         RTP.getInstance().getLogger().warning("Max: " + rtpWorld.getMaxRadius() + " Min: " + rtpWorld.getMinRadius());
         return null;
      }

      x += rtpWorld.getCenterX();
      z += rtpWorld.getCenterZ();
      return new Location(rtpWorld.getWorld(), (double)x, (double)69.0F, (double)z);
   }

   private static Location generateRound(RTPWorld rtpWorld) {
      int min = rtpWorld.getMinRadius();
      int max = rtpWorld.getMaxRadius() - min;
      double area = Math.PI * (double)(max - min) * (double)(max + min);
      double subArea = area * (new Random()).nextDouble();
      double r = Math.sqrt(subArea / Math.PI + (double)(min * min));
      double theta = (r - (double)((int)r)) * (double)2.0F * Math.PI;
      int x = (int)(r * Math.cos(theta));
      int z = (int)(r * Math.sin(theta));
      x += rtpWorld.getCenterX();
      z += rtpWorld.getCenterZ();
      return new Location(rtpWorld.getWorld(), (double)x, (double)69.0F, (double)z);
   }

   public static Location getSafeLocation(WORLD_TYPE type, World world, Location loc, int minY, int maxY, List<String> biomes) {
      switch (type) {
         case NETHER:
            return getLocAtNether(loc.getBlockX(), loc.getBlockZ(), minY, maxY, world, biomes);
         case NORMAL:
         default:
            return getLocAtNormal(loc.getBlockX(), loc.getBlockZ(), minY, maxY, world, biomes);
      }
   }

   private static Location getLocAtNormal(int x, int z, int minY, int maxY, World world, List<String> biomes) {
      Block b = getHighestBlock(x, z, world);
      if (!b.getType().isSolid() && !badBlock(b.getType().name(), x, z, world, (List)null)) {
         b = world.getBlockAt(x, b.getY() - 1, z);
      }

      return b.getY() >= minY && b.getY() <= maxY && !badBlock(b.getType().name(), x, z, world, biomes) ? new Location(world, (double)x, (double)(b.getY() + 1), (double)z) : null;
   }

   public static Block getHighestBlock(int x, int z, World world) {
      Block b = world.getHighestBlockAt(x, z);
      if (b.getType().toString().endsWith("AIR")) {
         b = world.getBlockAt(x, b.getY() - 1, z);
      }

      return b;
   }

   private static Location getLocAtNether(int x, int z, int minY, int maxY, World world, List<String> biomes) {
      for(int y = minY + 1; y < maxY; ++y) {
         Block block_current = world.getBlockAt(x, y, z);
         if (block_current.getType().name().endsWith("AIR") || !block_current.getType().isSolid()) {
            if (!block_current.getType().name().endsWith("AIR") && !block_current.getType().isSolid()) {
               String block_in = block_current.getType().name();
               if (badBlock(block_in, x, z, world, (List)null)) {
                  continue;
               }
            }

            String block = world.getBlockAt(x, y - 1, z).getType().name();
            if (!block.endsWith("AIR") && world.getBlockAt(x, y + 1, z).getType().name().endsWith("AIR") && !badBlock(block, x, z, world, biomes)) {
               return new Location(world, (double)x, (double)y, (double)z);
            }
         }
      }

      return null;
   }

   public static boolean badBlock(String block, int x, int z, World world, List<String> biomes) {
      for(String currentBlock : RTP.getInstance().getRTP().getBlockList()) {
         if (currentBlock.equalsIgnoreCase(block)) {
            return true;
         }
      }

      if (biomes != null && !biomes.isEmpty()) {
         String biomeCurrent = world.getBiome(x, z).name();

         for(String biome : biomes) {
            if (biomeCurrent.toUpperCase().contains(biome.toUpperCase())) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static void runChunkTest() {
      RTP.getInstance().getLogger().info("---------------- Starting chunk test!");
      World world = Bukkit.getWorld("world");
      cacheChunkAt(world, 32, -32, -32, -32);
   }

   private static void cacheTask(World world, int goal, int start, int xat, int zat) {
      ++zat;
      if (zat > goal) {
         zat = start;
         ++xat;
      }

      if (xat <= goal) {
         cacheChunkAt(world, goal, start, xat, zat);
      }

   }

   private static void cacheChunkAt(World world, int goal, int start, int xat, int zat) {
      CompletableFuture<Chunk> task = PaperLib.getChunkAtAsync(new Location(world, (double)(xat * 16), (double)0.0F, (double)(zat * 16)));
      task.thenAccept((chunk) -> {
         try {
            ChunkSnapshot snapshot = chunk.getChunkSnapshot(true, true, false);
            int maxy = snapshot.getHighestBlockYAt(8, 8);
            Biome biome = snapshot.getBiome(8, 8);
            RTP.getInstance().getDatabaseHandler().getDatabaseChunks().addChunk(chunk, maxy, biome);
         } catch (Throwable e) {
            e.printStackTrace();
            throw new RuntimeException();
         }
      }).thenRun(() -> cacheTask(world, goal, start, xat, zat));
   }
}
