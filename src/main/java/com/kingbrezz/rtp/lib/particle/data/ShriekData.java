package com.kingbrezz.rtp.lib.particle.data;

import com.kingbrezz.rtp.lib.particle.ParticleConstants;
import com.kingbrezz.rtp.lib.particle.ParticleEffect;
import com.kingbrezz.rtp.lib.particle.utils.ReflectionUtils;

public final class ShriekData extends ParticleData {
   private final int delay;

   public ShriekData(int delay) {
      this.delay = delay;
   }

   public int getDelay() {
      return this.delay;
   }

   public Object toNMSData() {
      if (!(ReflectionUtils.MINECRAFT_VERSION < (double)19.0F) && this.getEffect() == ParticleEffect.SHRIEK) {
         try {
            return ParticleConstants.PARTICLE_PARAM_SHRIEK_CONSTRUCTOR.newInstance(this.getDelay());
         } catch (Exception var2) {
            return null;
         }
      } else {
         return null;
      }
   }
}
