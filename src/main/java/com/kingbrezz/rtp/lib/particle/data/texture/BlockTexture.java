package com.kingbrezz.rtp.lib.particle.data.texture;

import com.kingbrezz.rtp.lib.particle.ParticleConstants;
import com.kingbrezz.rtp.lib.particle.PropertyType;
import com.kingbrezz.rtp.lib.particle.utils.ReflectionUtils;
import java.lang.reflect.Field;
import org.bukkit.Material;

public final class BlockTexture extends ParticleTexture {
   public BlockTexture(Material material) {
      super(material, (byte)0);
   }

   public BlockTexture(Material material, byte data) {
      super(material, data);
   }

   public Object toNMSData() {
      if (this.getMaterial() != null && this.getMaterial().isBlock() && this.getEffect() != null && this.getEffect().hasProperty(PropertyType.REQUIRES_BLOCK)) {
         if (ReflectionUtils.MINECRAFT_VERSION < (double)13.0F) {
            return super.toNMSData();
         } else {
            Object block = this.getBlockData(this.getMaterial());
            if (block == null) {
               return null;
            } else {
               try {
                  return ParticleConstants.PARTICLE_PARAM_BLOCK_CONSTRUCTOR.newInstance(this.getEffect().getNMSObject(), block);
               } catch (Exception var3) {
                  return null;
               }
            }
         }
      } else {
         return null;
      }
   }

   public Object getBlockData(Material material) {
      try {
         Object block;
         if (ReflectionUtils.MINECRAFT_VERSION < (double)17.0F) {
            Field blockField = ReflectionUtils.getFieldOrNull(ParticleConstants.BLOCKS_CLASS, material.name(), false);
            if (blockField == null) {
               return null;
            }

            block = ReflectionUtils.readField(blockField, (Object)null);
         } else {
            block = ParticleConstants.REGISTRY_GET_METHOD.invoke(ParticleConstants.BLOCK_REGISTRY, ReflectionUtils.getMinecraftKey(material.name().toLowerCase()));
         }

         return ParticleConstants.BLOCK_GET_BLOCK_DATA_METHOD.invoke(block);
      } catch (Exception var4) {
         return null;
      }
   }
}
