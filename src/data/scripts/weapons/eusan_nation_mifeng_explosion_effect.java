package data.scripts.weapons;

import com.fs.starfarer.api.Global;
import com.fs.starfarer.api.combat.*;
import java.awt.Color;
import com.fs.starfarer.api.loading.DamagingExplosionSpec;
import org.lazywizard.lazylib.MathUtils;
import org.lwjgl.util.vector.Vector2f;
/**
 *
 * @author Mayu
 */
public class eusan_nation_mifeng_explosion_effect implements ProximityExplosionEffect {

   private static final float FX_DURATION = 2.5f;
   private static final float NEBULA_RAMPUP = 0.15f;
   private static final Color BURST_COLOR = new Color(210, 118, 60, 155);
   private static final Color SMOKE_COLOR = new Color(75, 75, 75, 155);
   private static final float NEBULA_SIZE = 15.0f * (0.75f + (float)Math.random() * 0.5f);
   private static final float NEBULA_SIZE_MULT = 11.0f;
   private static final float SMOKE_RADIUS = 20.0f;
   private static final int SMOKE_COUNT = 2;
   private static final Color PARTICLE_COLOR = new Color(210, 77, 60, 255);
   private static final Color GLOW_COLOR = new Color(90, 75, 0, 45);
   private static final int PARTICLE_COUNT = 7;
   private static final float PARTICLE_SIZE_MIN = 1.0f;
   private static final float PARTICLE_SIZE_MAX = 2.0f;
   private static final float PARTICLE_BRIGHTNESS = 220f;
   private static final float VELMINMULT = 0.03f;
   private static final float VELMAXMULT = 0.3f;

   public void onExplosion(DamagingProjectileAPI explosion, DamagingProjectileAPI originalProjectile) {
      CombatEngineAPI engine = Global.getCombatEngine();
      Vector2f v_proj = new Vector2f(originalProjectile.getVelocity());
      Vector2f loc_boom = new Vector2f(explosion.getLocation());
      Vector2f v_boom = new Vector2f(explosion.getVelocity());
      Vector2f v_comp = (Vector2f)Vector2f.sub(v_proj, v_boom, new Vector2f()).scale(0.1f);

      engine.spawnExplosion(loc_boom, v_comp, BURST_COLOR, NEBULA_SIZE * FX_DURATION, 1.6666666f);
      engine.addSmoothParticle(loc_boom, v_comp, 150.0f, PARTICLE_BRIGHTNESS, 0.5f, Color.white);
      engine.addHitParticle(loc_boom, v_comp, 200.0f, PARTICLE_BRIGHTNESS, 1.6666666f, BURST_COLOR);
      engine.addNebulaSmokeParticle(loc_boom, v_comp, NEBULA_SIZE, NEBULA_SIZE_MULT, NEBULA_RAMPUP, 0.3f, 5.0f, SMOKE_COLOR);
      engine.addNebulaSmokeParticle(loc_boom, v_comp, NEBULA_SIZE, NEBULA_SIZE_MULT, NEBULA_RAMPUP, 0.6f, 5.0f, SMOKE_COLOR);

      /// Extra Damage
      DamagingExplosionSpec spec = new DamagingExplosionSpec(
              0.2f,
              60,
              40,
              75f,
              75f,
              CollisionClass.PROJECTILE_NO_FF,
              CollisionClass.PROJECTILE_FIGHTER,
              0,
              0,
              0,
              0,
              Color.BLACK,
              Color.BLACK
      );
      spec.setDamageType(DamageType.HIGH_EXPLOSIVE);
      spec.setShowGraphic(false);
      engine.spawnDamagingExplosion(spec, originalProjectile.getSource(), v_boom);

      for (int i = 0; i <= SMOKE_COUNT; ++i) {
         Vector2f random_point = new Vector2f(MathUtils.getRandomPointInCircle(loc_boom, SMOKE_RADIUS));

         engine.spawnExplosion(
                 random_point,
                 v_comp,
                 BURST_COLOR,
                 NEBULA_SIZE * 1.5f,
                 1.6666666f
         );

         engine.addNebulaSmokeParticle(
                 random_point,
                 v_comp,
                 NEBULA_SIZE / 2.0f,
                 NEBULA_SIZE_MULT,
                 NEBULA_RAMPUP,
                 0.3f,
                 5.0f,
                 SMOKE_COLOR
         );
      }

      float speed = v_proj.length();

      for (int j = 0; j <= PARTICLE_COUNT; ++j) {
         float angle = MathUtils.getRandomNumberInRange(0.0f, 360.0f);
         float vel = MathUtils.getRandomNumberInRange(speed * -VELMINMULT, speed * -VELMAXMULT);
         Vector2f vector = MathUtils.getPointOnCircumference(null, vel, angle);

         float particleSize = MathUtils.getRandomNumberInRange(PARTICLE_SIZE_MIN, PARTICLE_SIZE_MAX);

         engine.addHitParticle(loc_boom, vector, particleSize, PARTICLE_BRIGHTNESS, 5.0f, Color.white);
         engine.addHitParticle(loc_boom, vector, particleSize * FX_DURATION, PARTICLE_BRIGHTNESS, 3.75f, GLOW_COLOR);
      }

      for (int j = 0; j <= 36; ++j) {
         float angle = MathUtils.getRandomNumberInRange(0.0F, 360.0F);
         float vel = MathUtils.getRandomNumberInRange(speed * -0.03F, speed * -0.3F);
         Vector2f vector = MathUtils.getPointOnCircumference(null, vel * 1.5F, angle);

         engine.addHitParticle(
                 loc_boom,
                 vector,
                 MathUtils.getRandomNumberInRange(3.0f, 7.0f),
                 PARTICLE_BRIGHTNESS,
                 3.75f,
                 PARTICLE_COLOR
         );
      }
   }

}