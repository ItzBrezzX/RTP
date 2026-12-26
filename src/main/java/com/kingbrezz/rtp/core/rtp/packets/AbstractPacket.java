package com.kingbrezz.rtp.core.rtp.packets;

import com.comphenix.protocol.PacketType;
import com.comphenix.protocol.ProtocolLibrary;
import com.comphenix.protocol.events.PacketContainer;
import com.google.common.base.Objects;
import org.bukkit.entity.Player;

public abstract class AbstractPacket {
   protected PacketContainer handle;

   protected AbstractPacket(PacketContainer handle, PacketType type) {
      if (handle == null) {
         throw new IllegalArgumentException("Packet handle cannot be NULL.");
      } else if (!Objects.equal(handle.getType(), type)) {
         throw new IllegalArgumentException(handle.getHandle() + " is not a packet of type " + type);
      } else {
         this.handle = handle;
      }
   }

   public PacketContainer getHandle() {
      return this.handle;
   }

   public void sendPacket(Player receiver) {
      ProtocolLibrary.getProtocolManager().sendServerPacket(receiver, this.getHandle());
   }

   public void broadcastPacket() {
      ProtocolLibrary.getProtocolManager().broadcastServerPacket(this.getHandle());
   }

   /** @deprecated */
   @Deprecated
   public void recievePacket(Player sender) {
      try {
         ProtocolLibrary.getProtocolManager().receiveClientPacket(sender, this.getHandle());
      } catch (Exception e) {
         throw new RuntimeException("Cannot recieve packet.", e);
      }
   }

   public void receivePacket(Player sender) {
      try {
         ProtocolLibrary.getProtocolManager().receiveClientPacket(sender, this.getHandle());
      } catch (Exception e) {
         throw new RuntimeException("Cannot receive packet.", e);
      }
   }
}
