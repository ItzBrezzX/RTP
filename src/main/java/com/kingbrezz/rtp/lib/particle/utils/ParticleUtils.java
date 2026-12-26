package com.kingbrezz.rtp.lib.particle.utils;

import com.kingbrezz.rtp.lib.particle.ParticleBuilder;
import com.kingbrezz.rtp.lib.particle.ParticleConstants;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

public final class ParticleUtils {
   public static void sendBulk(Collection<Object> packets, Player player) {
      Object connection = ReflectionUtils.PLAYER_CONNECTION_CACHE.getConnection(player);

      for(Object packet : packets) {
         try {
            ParticleConstants.PLAYER_CONNECTION_SEND_PACKET_METHOD.invoke(connection, packet);
         } catch (Exception var6) {
         }
      }

   }

   public static void sendBulk(Collection<Object> packets, Collection<Player> players) {
      for(Player player : players) {
         sendBulk(packets, player);
      }

   }

   public static void sendBulk(Collection<Object> packets) {
      for(Player player : Bukkit.getOnlinePlayers()) {
         sendBulk(packets, player);
      }

   }

   public static void sendBulkBuilders(Collection<ParticleBuilder> builders, Player player) {
      sendBulk((Collection)builders.stream().map(ParticleBuilder::toPacket).collect(Collectors.toList()), player);
   }

   public static void sendBulkBuilders(Collection<ParticleBuilder> builders, Collection<Player> players) {
      List<Object> packets = (List)builders.stream().map(ParticleBuilder::toPacket).collect(Collectors.toList());

      for(Player player : players) {
         sendBulk(packets, player);
      }

   }

   public static void sendBulkBuilders(Collection<ParticleBuilder> builders) {
      List<Object> packets = (List)builders.stream().map(ParticleBuilder::toPacket).collect(Collectors.toList());

      for(Player player : Bukkit.getOnlinePlayers()) {
         sendBulk(packets, player);
      }

   }
}
