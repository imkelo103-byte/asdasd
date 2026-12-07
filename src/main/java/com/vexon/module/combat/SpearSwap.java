package com.vexon.module.combat;

import com.vexon.module.Category;
import com.vexon.module.Module;
import com.vexon.module.setting.Setting;
import net.minecraft.class_1661;
import net.minecraft.class_1743;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1893;
import net.minecraft.class_5321;
import net.minecraft.class_6880;
import net.minecraft.class_7923;
import net.minecraft.class_9304;
import net.minecraft.class_9334;

public final class SpearSwap extends Module {
   public static SpearSwap INSTANCE;
   private final Setting<Boolean> lunge = new Setting<Boolean>("Lunge", true);
   private final Setting<Boolean> sharpness = new Setting<Boolean>("Sharpness", false);
   private final Setting<Boolean> onlySword = new Setting<Boolean>("Only Sword", false);
   private final Setting<Boolean> onlyAxe = new Setting<Boolean>("Only Axe", false);
   private final Setting<Boolean> switchBack = new Setting<Boolean>("Switch Back", true);
   private final Setting<Float> switchDelay = new Setting<Float>("Switch Delay", 1.0F, 1.0F, 20.0F);
   private int previousSlot = -1;
   private int switchTicksRemaining = 0;
   private boolean attackHeld = false;

   public SpearSwap() {
      super("SpearSwap", Category.COMBAT);
      this.addSetting(this.lunge);
      this.addSetting(this.sharpness);
      this.addSetting(this.onlySword);
      this.addSetting(this.onlyAxe);
      this.addSetting(this.switchBack);
      this.addSetting(this.switchDelay);
      INSTANCE = this;
   }

   public void preAttack() {
      if (mc.field_1724 != null) {
         boolean wasHeld = this.attackHeld;
         this.attackHeld = true;
         if (!wasHeld && this.switchTicksRemaining <= 0) {
            class_1661 inventory = mc.field_1724.method_31548();
            int bestSlot = this.findBestWeaponSlot();
            if (bestSlot >= 0 && inventory.method_67532() != bestSlot) {
               this.previousSlot = inventory.method_67532();
               inventory.method_61496(bestSlot);
               this.switchTicksRemaining = Math.max(1, ((Float)this.switchDelay.getValue()).intValue());
            }
         }
      }
   }

   public void noAttack() {
      this.attackHeld = false;
   }

   public void onEnable() {
      this.previousSlot = -1;
      this.switchTicksRemaining = 0;
   }

   public void onDisable() {
      this.previousSlot = -1;
      this.switchTicksRemaining = 0;
   }

   public void onTick() {
      if (mc.field_1724 != null && mc.field_1690 != null) {
         class_1661 inventory = mc.field_1724.method_31548();
         if (this.switchTicksRemaining > 0) {
            --this.switchTicksRemaining;
            if (this.switchTicksRemaining == 0) {
               if ((Boolean)this.switchBack.getValue() && this.previousSlot >= 0 && this.previousSlot < 9 && inventory.method_67532() != this.previousSlot) {
                  inventory.method_61496(this.previousSlot);
               }

               this.previousSlot = -1;
            }
         }

         if (mc.field_1690.field_1886.method_1434()) {
            this.preAttack();
         } else {
            this.noAttack();
         }
      }
   }

   private int findBestWeaponSlot() {
      class_1661 inventory = mc.field_1724.method_31548();
      boolean requireSword = (Boolean)this.onlySword.getValue();
      boolean requireAxe = (Boolean)this.onlyAxe.getValue();
      boolean preferLunge = (Boolean)this.lunge.getValue();
      boolean preferSharpness = (Boolean)this.sharpness.getValue();
      int bestSlot = -1;
      int bestScore = Integer.MIN_VALUE;

      for(int slot = 0; slot < 9; ++slot) {
         class_1799 stack = inventory.method_5438(slot);
         if (!stack.method_7960()) {
            String itemPath = class_7923.field_41178.method_10221(stack.method_7909()).method_12832();
            String displayName = "";

            try {
               displayName = stack.method_7964().getString().toLowerCase();
            } catch (Throwable var17) {
            }

            boolean isSword = itemPath.endsWith("_sword");
            boolean isAxe = stack.method_7909() instanceof class_1743;
            boolean isSpearLike = stack.method_7909() == class_1802.field_8547 || stack.method_7909() == class_1802.field_49814 || itemPath.contains("spear") || displayName.contains("spear");
            boolean hasLunge = hasLungeEnchantment(stack);
            if ((!requireSword || isSword) && (!requireAxe || isAxe) && (requireSword || requireAxe || isSword || isAxe || isSpearLike || hasLunge)) {
               int score = 0;
               if (hasLunge) {
                  score += 500;
               }

               if (isSpearLike) {
                  score += 300;
               } else if (isSword) {
                  score += 200;
               } else if (isAxe) {
                  score += 100;
               }

               if (preferSharpness) {
                  score += getSharpnessLevel(stack) * 60;
               }

               if (score > bestScore) {
                  bestScore = score;
                  bestSlot = slot;
               }
            }
         }
      }

      return bestSlot;
   }

   private static boolean hasLungeEnchantment(class_1799 stack) {
      try {
         class_9304 enchantments = (class_9304)stack.method_58694(class_9334.field_49633);
         if (enchantments == null) {
            return false;
         }

         for(class_6880<?> entry : enchantments.method_57534()) {
            class_5321<?> enchantKey = (class_5321)entry.method_40230().orElse((Object)null);
            if (enchantKey != null) {
               if (enchantKey.equals(class_1893.field_50159) || enchantKey.equals(class_1893.field_50157) || enchantKey.equals(class_1893.field_9104)) {
                  return true;
               }

               if (enchantKey.method_29177().toString().toLowerCase().contains("lunge")) {
                  return true;
               }
            }
         }
      } catch (Throwable var5) {
      }

      return false;
   }

   private static int getSharpnessLevel(class_1799 stack) {
      try {
         class_9304 enchantments = (class_9304)stack.method_58694(class_9334.field_49633);
         if (enchantments == null) {
            return 0;
         }

         for(class_6880<?> entry : enchantments.method_57534()) {
            class_5321<?> enchantKey = (class_5321)entry.method_40230().orElse((Object)null);
            if (enchantKey != null && enchantKey.equals(class_1893.field_9118)) {
               return enchantments.method_57536(entry);
            }
         }
      } catch (Throwable var6) {
      }

      return 0;
   }
}
