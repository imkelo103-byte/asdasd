package com.vexon.module.combat;

import com.vexon.module.ActivatableModule;
import com.vexon.module.Category;
import com.vexon.module.setting.Setting;
import net.minecraft.class_1268;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_239;
import net.minecraft.class_2596;
import net.minecraft.class_2749;
import net.minecraft.class_3965;

public final class DoubleAnchor extends ActivatableModule {
   private final Setting<Float> delay = new Setting<Float>("Delay", 0.0F, 0.0F, 20.0F);
   private final Setting<Float> totemSlot = new Setting<Float>("Totem Slot", 1.0F, 1.0F, 9.0F);
   private final Setting<Boolean> switchBack = new Setting<Boolean>("Switch Back", false);
   private int delayTicks;
   private int step;
   private boolean running;
   private class_2338 anchorPos;
   private boolean waitingForHealthPacket;

   public DoubleAnchor() {
      super("Double Anchor", Category.COMBAT);
      this.addSetting(this.delay);
      this.addSetting(this.totemSlot);
      this.addSetting(this.switchBack);
   }

   public void onEnable() {
      this.resetSequence();
      this.running = false;
      this.waitingForHealthPacket = false;
      this.anchorPos = null;
      super.onEnable();
   }

   public void onDisable() {
      this.resetSequence();
      this.running = false;
      this.waitingForHealthPacket = false;
      this.anchorPos = null;
      super.onDisable();
   }

   public void onActivationKeyPressed() {
      if (this.isEnabled()) {
         this.resetSequence();
         this.running = true;
         this.waitingForHealthPacket = false;
         this.anchorPos = null;
      }
   }

   public void onPacketReceive(class_2596<?> packet) {
      if ((Boolean)this.switchBack.getValue() && this.waitingForHealthPacket && packet instanceof class_2749) {
         this.waitingForHealthPacket = false;
         if (mc.field_1724 != null) {
            int anchorSlot = findHotbarSlot(class_1802.field_23141);
            if (anchorSlot != -1) {
               mc.field_1724.method_31548().method_61496(anchorSlot);
            }
         }
      }

   }

   public void onTick() {
      if (this.running && mc.field_1755 == null && mc.field_1724 != null && mc.field_1687 != null) {
         boolean hasAnchor = false;
         boolean hasGlowstone = false;

         for(int slot = 0; slot < 9; ++slot) {
            class_1799 stack = mc.field_1724.method_31548().method_5438(slot);
            if (stack.method_31574(class_1802.field_23141)) {
               hasAnchor = true;
            }

            if (stack.method_31574(class_1802.field_8801)) {
               hasGlowstone = true;
            }
         }

         if (hasAnchor && hasGlowstone) {
            class_239 requiredDelay = mc.field_1765;
            if (requiredDelay instanceof class_3965) {
               class_3965 blockHit = (class_3965)requiredDelay;
               if (mc.field_1687.method_8320(blockHit.method_17777()).method_27852(class_2246.field_10124)) {
                  this.running = false;
                  this.resetSequence();
               } else {
                  int requiredDelay = Math.max(0, ((Float)this.delay.getValue()).intValue());
                  if (this.delayTicks < requiredDelay) {
                     ++this.delayTicks;
                  } else {
                     switch (this.step) {
                        case 0:
                           selectHotbarItem(class_1802.field_23141);
                           break;
                        case 1:
                           useBlock(blockHit);
                           break;
                        case 2:
                           selectHotbarItem(class_1802.field_8801);
                           break;
                        case 3:
                           useBlock(blockHit);
                           break;
                        case 4:
                           selectHotbarItem(class_1802.field_23141);
                           break;
                        case 5:
                           useBlock(blockHit);
                           break;
                        case 6:
                           selectHotbarItem(class_1802.field_8801);
                           break;
                        case 7:
                           useBlock(blockHit);
                           break;
                        case 8:
                           int slot = ((Float)this.totemSlot.getValue()).intValue() - 1;
                           if (slot >= 0 && slot <= 8) {
                              mc.field_1724.method_31548().method_61496(slot);
                           }

                           this.anchorPos = blockHit.method_17777();
                           break;
                        case 9:
                           useBlock(blockHit);
                           if ((Boolean)this.switchBack.getValue()) {
                              this.waitingForHealthPacket = true;
                           }
                           break;
                        case 10:
                           this.running = false;
                           this.resetSequence();
                           return;
                     }

                     ++this.step;
                  }
               }
            } else {
               this.running = false;
               this.resetSequence();
            }
         } else {
            this.running = false;
            this.resetSequence();
         }
      }
   }

   private void resetSequence() {
      this.delayTicks = 0;
      this.step = 0;
   }

   private static int findHotbarSlot(class_1792 item) {
      for(int slot = 0; slot < 9; ++slot) {
         if (mc.field_1724.method_31548().method_5438(slot).method_31574(item)) {
            return slot;
         }
      }

      return -1;
   }

   private static void selectHotbarItem(class_1792 item) {
      int slot = findHotbarSlot(item);
      if (slot != -1) {
         mc.field_1724.method_31548().method_61496(slot);
      }

   }

   private static void useBlock(class_3965 hit) {
      mc.field_1761.method_2896(mc.field_1724, class_1268.field_5808, hit);
      mc.field_1724.method_6104(class_1268.field_5808);
   }
}
