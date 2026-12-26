package com.kingbrezz.rtp.lib.particle.data;

import com.kingbrezz.rtp.lib.particle.ParticleConstants;
import com.kingbrezz.rtp.lib.particle.ParticleEffect;
import com.kingbrezz.rtp.lib.particle.utils.ReflectionUtils;

public final class SculkChargeData extends ParticleData {
   private final float roll;

   public SculkChargeData(float roll) {
      this.roll = roll;
   }

   public float getRoll() {
      return this.roll;
   }

   public Object toNMSData() {
      if (!(ReflectionUtils.MINECRAFT_VERSION < (double)19.0F) && this.getEffect() == ParticleEffect.SCULK_CHARGE) {
         try {
            return ParticleConstants.PARTICLE_PARAM_SCULK_CHARGE_CONSTRUCTOR.newInstance(this.getRoll());
         } catch (Exception var2) {
            return null;
         }
      } else {
         return null;
      }
   }
}
