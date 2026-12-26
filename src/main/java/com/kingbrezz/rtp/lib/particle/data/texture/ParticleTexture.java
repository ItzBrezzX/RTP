package com.kingbrezz.rtp.lib.particle.data.texture;

import com.kingbrezz.rtp.lib.particle.ParticleEffect;
import com.kingbrezz.rtp.lib.particle.data.ParticleData;
import org.bukkit.Material;

public class ParticleTexture extends ParticleData {
   private final Material material;
   private final byte data;

   ParticleTexture(Material material, byte data) {
      this.material = material;
      this.data = data;
   }

   public Material getMaterial() {
      return this.material;
   }

   public byte getData() {
      return this.data;
   }

   public Object toNMSData() {
      int id = this.getMaterial().getId();
      byte data = this.getData();
      return this.getEffect() == ParticleEffect.ITEM_CRACK ? new int[]{id, data} : new int[]{id | data << 12};
   }
}
