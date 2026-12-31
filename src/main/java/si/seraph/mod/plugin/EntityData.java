package si.seraph.mod.plugin;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@PluginNamedType(
   name = "entity",
   type = EntityData.class
)
public final class EntityData {
   private final int id;
   @NotNull
   private final String name;
   @NotNull
   private final String type;
   private final double x;
   private final double y;
   private final double z;
   private final float health;
   private final float maxHealth;
   private final boolean isDead;

   public EntityData(int id, @NotNull String name, @NotNull String type, double x, double y, double z, float health, float maxHealth, boolean isDead) {
      this.id = id;
      this.name = name;
      this.type = type;
      this.x = x;
      this.y = y;
      this.z = z;
      this.health = health;
      this.maxHealth = maxHealth;
      this.isDead = isDead;
   }

   public final int getId() {
      return this.id;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final String getType() {
      return this.type;
   }

   public final double getX() {
      return this.x;
   }

   public final double getY() {
      return this.y;
   }

   public final double getZ() {
      return this.z;
   }

   public final float getHealth() {
      return this.health;
   }

   public final float getMaxHealth() {
      return this.maxHealth;
   }

   public final boolean isDead() {
      return this.isDead;
   }

   public final int component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.name;
   }

   @NotNull
   public final String component3() {
      return this.type;
   }

   public final double component4() {
      return this.x;
   }

   public final double component5() {
      return this.y;
   }

   public final double component6() {
      return this.z;
   }

   public final float component7() {
      return this.health;
   }

   public final float component8() {
      return this.maxHealth;
   }

   public final boolean component9() {
      return this.isDead;
   }

   @NotNull
   public final EntityData copy(int id, @NotNull String name, @NotNull String type, double x, double y, double z, float health, float maxHealth, boolean isDead) {
      return new EntityData(id, name, type, x, y, z, health, maxHealth, isDead);
   }

   @NotNull
   @Override
   public String toString() {
      return "EntityData(id="
         + this.id
         + ", name="
         + this.name
         + ", type="
         + this.type
         + ", x="
         + this.x
         + ", y="
         + this.y
         + ", z="
         + this.z
         + ", health="
         + this.health
         + ", maxHealth="
         + this.maxHealth
         + ", isDead="
         + this.isDead
         + ')';
   }

   @Override
   public int hashCode() {
      int hash = Integer.hashCode(this.id);
      hash = hash * 31 + this.name.hashCode();
      hash = hash * 31 + this.type.hashCode();
      hash = hash * 31 + Double.hashCode(this.x);
      hash = hash * 31 + Double.hashCode(this.y);
      hash = hash * 31 + Double.hashCode(this.z);
      hash = hash * 31 + Float.hashCode(this.health);
      hash = hash * 31 + Float.hashCode(this.maxHealth);
      return hash * 31 + Boolean.hashCode(this.isDead);
   }

   @Override
   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof EntityData)) {
         return false;
      } else {
         EntityData entityData = (EntityData)other;
         if (this.id != entityData.id) {
            return false;
         } else if (!Intrinsics.areEqual(this.name, entityData.name)) {
            return false;
         } else if (!Intrinsics.areEqual(this.type, entityData.type)) {
            return false;
         } else if (Double.compare(this.x, entityData.x) != 0) {
            return false;
         } else if (Double.compare(this.y, entityData.y) != 0) {
            return false;
         } else if (Double.compare(this.z, entityData.z) != 0) {
            return false;
         } else if (Float.compare(this.health, entityData.health) != 0) {
            return false;
         } else {
            return Float.compare(this.maxHealth, entityData.maxHealth) == 0 && this.isDead == entityData.isDead;
         }
      }
   }
}
