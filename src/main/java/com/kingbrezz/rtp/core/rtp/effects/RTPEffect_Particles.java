package com.kingbrezz.rtp.core.rtp.effects;

import com.kingbrezz.rtp.RTP;
import com.kingbrezz.rtp.compat.AsyncHandler;
import com.kingbrezz.rtp.internal.file.FileOther;
import com.kingbrezz.rtp.lib.particle.ParticleEffect;
import com.kingbrezz.rtp.lib.particle.data.ParticleData;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public class RTPEffect_Particles {
   private boolean enabled;
   private final List<ParticleEffect> effects = new ArrayList();
   private String shape;
   private final int precision = 16;
   public static String[] shapeTypes = new String[]{"SCAN", "EXPLODE", "TELEPORT"};

   void load() {
      FileOther.FILETYPE config = this.getPl().getFiles().getType(FileOther.FILETYPE.EFFECTS);
      this.enabled = config.getBoolean("Particles.Enabled");
      if (this.enabled) {
         List<String> types;
         if (config.isList("Particles.Type")) {
            types = config.getStringList("Particles.Type");
         } else {
            types = new ArrayList();
            types.add(config.getString("Particles.Type"));
         }

         String typeTrying = null;

         try {
            for(String type : types) {
               this.effects.add(ParticleEffect.valueOf(type.toUpperCase()));
            }
         } catch (NullPointerException | IllegalArgumentException var6) {
            this.effects.clear();
            this.effects.add(ParticleEffect.ASH);
            this.getPl().getLogger().severe("The particle '" + typeTrying + "' doesn't exist! Default particle enabled... Try using '/rtp info particles' to get a list of available particles");
         } catch (NoClassDefFoundError | ExceptionInInitializerError var7) {
            this.effects.clear();
            this.getPl().getLogger().severe("The particle '" + typeTrying + "' created a fatal error when loading particles! Your MC version isn't supported!");
            this.enabled = false;
         }

         this.shape = config.getString("Particles.Shape").toUpperCase();
         if (!Arrays.asList(shapeTypes).contains(this.shape)) {
            this.getPl().getLogger().severe("The particle shape '" + this.shape + "' doesn't exist! Default particle shape enabled...");
            this.getPl().getLogger().severe("Try using '/rtp info shapes' to get a list of shapes, or: " + Arrays.asList(shapeTypes));
            this.shape = shapeTypes[0];
         }

      }
   }

   public void display(Player p) {
      if (this.enabled) {
         AsyncHandler.async(() -> {
            try {
               switch (this.shape) {
                  case "TELEPORT":
                     this.partTeleport(p);
                     break;
                  case "EXPLODE":
                     this.partExplosion(p);
                     break;
                  case String:
                  case "SCAN":
                  default:
                     this.partScan(p);
               }
            } catch (Exception e) {
               e.printStackTrace();
            }

         });
      }
   }

   private void partScan(Player p) {
      Location loc = p.getLocation().add(new Vector((double)0.0F, (double)1.75F, (double)0.0F));

      for(int index = 1; index < 16; ++index) {
         Vector vec = this.getVecCircle(index);

         for(ParticleEffect effect : this.effects) {
            effect.display(loc.clone().add(vec), new Vector((double)0.0F, (double)-0.125F, (double)0.0F), 0.15F, 0, (ParticleData)null, (Player[])(p));
         }
      }

   }

   private void partTeleport(Player p) {
      Location loc = p.getLocation();

      for(float y = 2.5F; y > 0.0F; y -= 0.25F) {
         for(int index = 1; index < 16; ++index) {
            Vector vec = this.getVecCircle(index).add(new Vector(0.0F, y, 0.0F));

            for(ParticleEffect effect : this.effects) {
               effect.display(loc.clone().add(vec), p);
            }
         }
      }

   }

   private void partExplosion(Player p) {
      Location loc = p.getLocation().add(new Vector(0, 1, 0));

      for(int index = 1; index < 16; ++index) {
         Vector vec = this.getVecCircle(index);

         for(ParticleEffect effect : this.effects) {
            effect.display(loc.clone().add(vec), vec, 1.5F, 0, (ParticleData)null, (Player[])(p));
         }
      }

   }

   private Vector getVecCircle(int index) {
      double p1 = (double)index * Math.PI / (double)8.0F;
      double p2 = (double)(index - 1) * Math.PI / (double)8.0F;
      int radius = 3;
      double x1 = Math.cos(p1) * (double)radius;
      double x2 = Math.cos(p2) * (double)radius;
      double z1 = Math.sin(p1) * (double)radius;
      double z2 = Math.sin(p2) * (double)radius;
      return new Vector(x2 - x1, (double)0.0F, z2 - z1);
   }

   private RTP getPl() {
      return RTP.getInstance();
   }
}
