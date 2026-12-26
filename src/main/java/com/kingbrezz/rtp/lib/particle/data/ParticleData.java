package com.kingbrezz.rtp.lib.particle.data;

import com.kingbrezz.rtp.lib.particle.ParticleEffect;

public abstract class ParticleData {
   private ParticleEffect effect;

   public void setEffect(ParticleEffect effect) {
      this.effect = effect;
   }

   public abstract Object toNMSData();

   public ParticleEffect getEffect() {
      return this.effect;
   }
}
