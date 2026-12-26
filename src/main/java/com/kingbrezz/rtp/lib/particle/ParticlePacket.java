package com.kingbrezz.rtp.lib.particle;

import com.kingbrezz.rtp.lib.particle.data.ParticleData;
import com.kingbrezz.rtp.lib.particle.data.SculkChargeData;
import com.kingbrezz.rtp.lib.particle.data.ShriekData;
import com.kingbrezz.rtp.lib.particle.data.VibrationData;
import com.kingbrezz.rtp.lib.particle.data.color.DustData;
import com.kingbrezz.rtp.lib.particle.data.color.NoteColor;
import com.kingbrezz.rtp.lib.particle.data.color.ParticleColor;
import com.kingbrezz.rtp.lib.particle.data.color.RegularColor;
import com.kingbrezz.rtp.lib.particle.data.texture.BlockTexture;
import com.kingbrezz.rtp.lib.particle.data.texture.ItemTexture;
import com.kingbrezz.rtp.lib.particle.utils.ReflectionUtils;
import java.lang.reflect.Constructor;
import org.bukkit.Location;
import org.bukkit.Material;

public final class ParticlePacket {
   private final ParticleEffect particle;
   private final float offsetX;
   private final float offsetY;
   private final float offsetZ;
   private final float speed;
   private final int amount;
   private final ParticleData particleData;

   public ParticlePacket(ParticleEffect particle, float offsetX, float offsetY, float offsetZ, float speed, int amount, ParticleData particleData) {
      this.offsetX = offsetX;
      this.offsetY = offsetY;
      this.offsetZ = offsetZ;
      this.speed = speed;
      this.amount = amount;
      if (ReflectionUtils.MINECRAFT_VERSION > (double)17.0F) {
         if (particle == ParticleEffect.BARRIER) {
            this.particle = ParticleEffect.BLOCK_MARKER;
            this.particleData = new BlockTexture(Material.BARRIER);
            this.particleData.setEffect(ParticleEffect.BLOCK_MARKER);
            return;
         }

         if (particle == ParticleEffect.LIGHT) {
            this.particle = ParticleEffect.BLOCK_MARKER;
            this.particleData = new BlockTexture(Material.LIGHT);
            this.particleData.setEffect(ParticleEffect.BLOCK_MARKER);
            return;
         }
      }

      this.particle = particle;
      this.particleData = particleData;
   }

   public ParticlePacket(ParticleEffect particle, float offsetX, float offsetY, float offsetZ, float speed, int amount) {
      this(particle, offsetX, offsetY, offsetZ, speed, amount, (ParticleData)null);
   }

   public ParticleEffect getParticle() {
      return this.particle;
   }

   public float getOffsetX() {
      return this.offsetX;
   }

   public float getOffsetY() {
      return this.offsetY;
   }

   public float getOffsetZ() {
      return this.offsetZ;
   }

   public float getSpeed() {
      return this.speed;
   }

   public int getAmount() {
      return this.amount;
   }

   public ParticleData getParticleData() {
      return this.particleData;
   }

   public Object createPacket(Location location) {
      try {
         ParticleEffect effect = this.getParticle();
         ParticleData data = this.getParticleData();
         double version = ReflectionUtils.MINECRAFT_VERSION;
         if (effect == null || effect.getFieldName().equals("NONE")) {
            return null;
         }

         if (data != null) {
            if (data.getEffect() != effect) {
               return null;
            }

            Object nmsData = data.toNMSData();
            if (nmsData == null) {
               return null;
            }

            if ((!(data instanceof DustData) || !(version >= (double)13.0F)) && (!(data instanceof VibrationData) || !(version >= (double)17.0F)) && (!(data instanceof ShriekData) || !(version >= (double)19.0F)) && (!(data instanceof SculkChargeData) || !(version >= (double)19.0F)) && (!(data instanceof RegularColor) || !(version >= (double)17.0F) || !effect.hasProperty(PropertyType.DUST))) {
               if ((!(data instanceof BlockTexture) || !effect.hasProperty(PropertyType.REQUIRES_BLOCK)) && (!(data instanceof ItemTexture) || !effect.hasProperty(PropertyType.REQUIRES_ITEM))) {
                  if (data instanceof ParticleColor && effect.hasProperty(PropertyType.COLORABLE)) {
                     return this.createColoredParticlePacket(location, nmsData);
                  }

                  return null;
               }

               return this.createTexturedParticlePacket(location, nmsData);
            }

            return this.createGenericParticlePacket(location, nmsData);
         }

         if (!effect.hasProperty(PropertyType.REQUIRES_BLOCK) && !effect.hasProperty(PropertyType.REQUIRES_ITEM)) {
            return this.createPacket(effect.getNMSObject(), (float)location.getX(), (float)location.getY(), (float)location.getZ(), this.getOffsetX(), this.getOffsetY(), this.getOffsetZ(), this.getSpeed(), this.getAmount(), new int[0]);
         }
      } catch (Exception var7) {
      }

      return null;
   }

   private Object createGenericParticlePacket(Location location, Object param) {
      return this.createPacket(param, (float)location.getX(), (float)location.getY(), (float)location.getZ(), this.getOffsetX(), this.getOffsetY(), this.getOffsetZ(), this.getSpeed(), this.getAmount(), new int[0]);
   }

   private Object createTexturedParticlePacket(Location location, Object param) {
      ParticleEffect effect = this.getParticle();
      double version = ReflectionUtils.MINECRAFT_VERSION;
      return this.createPacket(version < (double)13.0F ? effect.getNMSObject() : param, (float)location.getX(), (float)location.getY(), (float)location.getZ(), this.getOffsetX(), this.getOffsetY(), this.getOffsetZ(), this.getSpeed(), this.getAmount(), version < (double)13.0F ? (int[])param : new int[0]);
   }

   private Object createColoredParticlePacket(Location location, Object param) {
      ParticleEffect effect = this.getParticle();
      ParticleData data = this.getParticleData();
      if (data instanceof NoteColor && effect.equals(ParticleEffect.NOTE)) {
         return this.createPacket(effect.getNMSObject(), (float)location.getX(), (float)location.getY(), (float)location.getZ(), ((NoteColor)data).getRed(), 0.0F, 0.0F, this.getSpeed(), this.getAmount(), new int[0]);
      } else if (data instanceof RegularColor) {
         RegularColor color = (RegularColor)data;
         return !(ReflectionUtils.MINECRAFT_VERSION < (double)13.0F) && effect.equals(ParticleEffect.REDSTONE) ? this.createPacket(param, (float)location.getX(), (float)location.getY(), (float)location.getZ(), this.getOffsetX(), this.getOffsetY(), this.getOffsetZ(), this.getSpeed(), this.getAmount(), new int[0]) : this.createPacket(effect.getNMSObject(), (float)location.getX(), (float)location.getY(), (float)location.getZ(), effect.equals(ParticleEffect.REDSTONE) && color.getRed() == 0.0F ? Float.MIN_NORMAL : color.getRed(), color.getGreen(), color.getBlue(), 1.0F, 0, new int[0]);
      } else {
         return null;
      }
   }

   private Object createPacket(Object param, float locationX, float locationY, float locationZ, float offsetX, float offsetY, float offsetZ, float speed, int amount, int[] data) {
      Constructor packetConstructor = ParticleConstants.PACKET_PLAY_OUT_WORLD_PARTICLES_CONSTRUCTOR;

      try {
         if (ReflectionUtils.MINECRAFT_VERSION < (double)13.0F) {
            return packetConstructor.newInstance(param, true, locationX, locationY, locationZ, offsetX, offsetY, offsetZ, speed, amount, data);
         } else {
            return ReflectionUtils.MINECRAFT_VERSION < (double)15.0F ? packetConstructor.newInstance(param, true, locationX, locationY, locationZ, offsetX, offsetY, offsetZ, speed, amount) : packetConstructor.newInstance(param, true, (double)locationX, (double)locationY, (double)locationZ, offsetX, offsetY, offsetZ, speed, amount);
         }
      } catch (Exception var13) {
         return null;
      }
   }
}
