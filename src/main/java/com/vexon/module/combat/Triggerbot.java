package com.vexon.module.combat;

import com.vexon.module.Category;
import com.vexon.module.Module;
import com.vexon.module.client.Friends;
import com.vexon.module.setting.Setting;
import net.minecraft.class_1268;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_239;
import net.minecraft.class_3966;
import net.minecraft.class_746;
import net.minecraft.class_239.class_240;

public final class Triggerbot extends Module {
   private final Setting<Boolean> onlyCrit = new Setting<Boolean>("Only Crit", false);
   private final Setting<Boolean> checkShield = new Setting<Boolean>("Check Shield", false);
   private int attackCooldownTicks;

   public Triggerbot() {
      super("Triggerbot", Category.COMBAT);
      this.addSetting(this.onlyCrit);
      this.addSetting(this.checkShield);
   }

   public void onEnable() {
      this.attackCooldownTicks = 0;
   }

   public void onDisable() {
      this.attackCooldownTicks = 0;
   }

   public void onTick() {
      if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1755 == null) {
         if (this.attackCooldownTicks > 0) {
            --this.attackCooldownTicks;
         } else if (mc.field_1765 != null && mc.field_1765.method_17783() == class_240.field_1331) {
            class_239 var2 = mc.field_1765;
            if (var2 instanceof class_3966) {
               class_3966 entityHit = (class_3966)var2;
               class_1297 targetEntity = entityHit.method_17782();
               if (targetEntity instanceof class_1309) {
                  class_1309 livingTarget = (class_1309)targetEntity;
                  if (targetEntity != mc.field_1724) {
                     if (targetEntity instanceof class_1657) {
                        class_1657 playerTarget = (class_1657)targetEntity;
                        if (Friends.isAntiTriggerbot() && Friends.isFriend(playerTarget.method_5477().getString())) {
                           return;
                        }
                     }

                     if (mc.field_1690.field_1886.method_1434()) {
                        return;
                     }

                     if ((Boolean)this.onlyCrit.getValue()) {
                        class_746 player = mc.field_1724;
                        if (player.field_6017 <= (double)0.05F || player.method_24828() || player.method_5799() || player.method_5771() || player.method_6101() || player.method_5765() || player.method_5624()) {
                           return;
                        }
                     }

                     if ((Boolean)this.checkShield.getValue()) {
                        class_1799 mainHand = livingTarget.method_6047();
                        class_1799 offHand = livingTarget.method_6079();
                        if ((mainHand.method_31574(class_1802.field_8255) || offHand.method_31574(class_1802.field_8255)) && livingTarget.method_6039()) {
                           return;
                        }
                     }

                     mc.field_1761.method_2918(mc.field_1724, targetEntity);
                     mc.field_1724.method_6104(class_1268.field_5808);
                     this.attackCooldownTicks = 9;
                     return;
                  }
               }

            }
         }
      }
   }
}
