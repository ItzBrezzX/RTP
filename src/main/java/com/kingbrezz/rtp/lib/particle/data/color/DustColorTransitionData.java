package com.kingbrezz.rtp.lib.particle.data.color;

import com.kingbrezz.rtp.lib.particle.ParticleConstants;
import com.kingbrezz.rtp.lib.particle.ParticleEffect;
import com.kingbrezz.rtp.lib.particle.utils.ReflectionUtils;
import java.awt.Color;

public final class DustColorTransitionData extends DustData {
   private final int fadeRed;
   private final int fadeGreen;
   private final int fadeBlue;

   public DustColorTransitionData(Color color, Color fadeColor, float size) {
      super(color, size);
      this.fadeRed = fadeColor.getRed();
      this.fadeGreen = fadeColor.getGreen();
      this.fadeBlue = fadeColor.getBlue();
   }

   public DustColorTransitionData(int red, int green, int blue, int fadeRed, int fadeGreen, int fadeBlue, float size) {
      super(red, green, blue, size);
      this.fadeRed = fadeRed;
      this.fadeGreen = fadeGreen;
      this.fadeBlue = fadeBlue;
   }

   public float getFadeRed() {
      return (float)this.fadeRed / 255.0F;
   }

   public float getFadeGreen() {
      return (float)this.fadeGreen / 255.0F;
   }

   public float getFadeBlue() {
      return (float)this.fadeBlue / 255.0F;
   }

   public Object toNMSData() {
      if (!(ReflectionUtils.MINECRAFT_VERSION < (double)17.0F) && this.getEffect() == ParticleEffect.DUST_COLOR_TRANSITION) {
         Object fadeStart = ReflectionUtils.createVector3fa(this.getRed(), this.getGreen(), this.getBlue());
         Object fadeEnd = ReflectionUtils.createVector3fa(this.getFadeRed(), this.getFadeGreen(), this.getFadeBlue());

         try {
            return ParticleConstants.PARTICLE_PARAM_DUST_COLOR_TRANSITION_CONSTRUCTOR.newInstance(fadeStart, fadeEnd, this.getSize());
         } catch (Exception var4) {
            return null;
         }
      } else {
         return null;
      }
   }
}
