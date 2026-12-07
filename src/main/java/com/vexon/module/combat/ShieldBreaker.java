package com.vexon.module.combat;

import com.vexon.module.Category;
import com.vexon.module.Module;
import com.vexon.module.setting.Setting;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1743;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_3966;
import net.minecraft.class_239.class_240;

public final class ShieldBreaker extends Module {
   private final Setting<Boolean> switchBack = new Setting<Boolean>("Switch Back", true);
   private final Setting<Float> switchDelay = new Setting<Float>("Switch Delay", 0.0F, 0.0F, 500.0F);
   private boolean trackingBlockingTarget;
   private long blockStartTime = -1L;
   private boolean hasBrokenShield;
   private boolean didSwitchSlot;
   private int previousSlot = -1;

   public ShieldBreaker() {
      super("Shield Breaker", Category.COMBAT);
      this.addSetting(this.switchBack);
      this.addSetting(this.switchDelay);
   }

   public void onEnable() {
      this.resetState();
      super.onEnable();
   }

   public void onDisable() {
      if (this.hasBrokenShield && (Boolean)this.switchBack.getValue() && this.didSwitchSlot && mc.field_1724 != null) {
         selectHotbarSlot(this.previousSlot);
      }

      this.resetState();
      super.onDisable();
   }

   private void resetState() {
      this.trackingBlockingTarget = false;
      this.blockStartTime = -1L;
      this.hasBrokenShield = false;
      this.didSwitchSlot = false;
      this.previousSlot = -1;
   }

   public void onTick() {
      if (mc.field_1724 != null && mc.field_1687 != null) {
         class_1657 blockingTarget = null;
         if (mc.field_1765 != null && mc.field_1765.method_17783() == class_240.field_1331) {
            class_1297 entity = ((class_3966)mc.field_1765).method_17782();
            if (entity instanceof class_1657) {
               class_1657 player = (class_1657)entity;
               if (player != mc.field_1724) {
                  blockingTarget = player;
               }
            }
         }

         if (blockingTarget != null && blockingTarget.method_6039()) {
            if (!this.trackingBlockingTarget) {
               this.trackingBlockingTarget = true;
               this.blockStartTime = System.currentTimeMillis();
            }

            long delayMs = ((Float)this.switchDelay.getValue()).longValue();
            if (!this.hasBrokenShield && this.blockStartTime >= 0L && System.currentTimeMillis() - this.blockStartTime >= delayMs) {
               int bestTier = -1;
               int bestSlot = -1;

               for(int slot = 0; slot < 9; ++slot) {
                  class_1799 stack = mc.field_1724.method_31548().method_5438(slot);
                  if (stack.method_7909() instanceof class_1743) {
                     int tier;
                     if (stack.method_31574(class_1802.field_22025)) {
                        tier = 6;
                     } else if (stack.method_31574(class_1802.field_8556)) {
                        tier = 5;
                     } else if (stack.method_31574(class_1802.field_8475)) {
                        tier = 4;
                     } else if (stack.method_31574(class_1802.field_8825)) {
                        tier = 3;
                     } else if (stack.method_31574(class_1802.field_8062)) {
                        tier = 2;
                     } else if (stack.method_31574(class_1802.field_8406)) {
                        tier = 1;
                     } else {
                        tier = 0;
                     }

                     if (tier > bestTier) {
                        bestTier = tier;
                        bestSlot = slot;
                     }
                  }
               }

               if (bestSlot != -1) {
                  this.previousSlot = mc.field_1724.method_31548().method_67532();
                  if (this.previousSlot != bestSlot) {
                     selectHotbarSlot(bestSlot);
                     this.didSwitchSlot = true;
                  }

                  mc.field_1761.method_2918(mc.field_1724, blockingTarget);
                  mc.field_1724.method_6104(class_1268.field_5808);
                  this.hasBrokenShield = true;
               }
            }

         } else {
            if (this.trackingBlockingTarget) {
               this.trackingBlockingTarget = false;
               this.blockStartTime = -1L;
            }

            if (this.hasBrokenShield) {
               if ((Boolean)this.switchBack.getValue() && this.didSwitchSlot && this.previousSlot != -1) {
                  selectHotbarSlot(this.previousSlot);
               }

               this.hasBrokenShield = false;
               this.didSwitchSlot = false;
               this.previousSlot = -1;
            }

         }
      }
   }

   private static void selectHotbarSlot(int slot) {
      if (mc.field_1724 != null) {
         if (slot >= 0 && slot <= 8) {
            mc.field_1724.method_31548().method_61496(slot);
         }
      }
   }
}
