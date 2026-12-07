package com.vexon.module.combat;

import com.vexon.mixin.HandledScreenAccessor;
import com.vexon.module.Category;
import com.vexon.module.Module;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1802;
import net.minecraft.class_437;
import net.minecraft.class_465;

public final class HoverTotem extends Module {
   private int lastSwappedSlotId = -1;

   public HoverTotem() {
      super("Hover Totem", Category.COMBAT);
   }

   public void onDisable() {
      this.lastSwappedSlotId = -1;
      super.onDisable();
   }

   public void onTick() {
      if (mc.field_1724 != null && mc.field_1761 != null) {
         class_437 var2 = mc.field_1755;
         if (var2 instanceof class_465) {
            class_465<?> handledScreen = (class_465)var2;
            class_1735 focusedSlot = ((HandledScreenAccessor)handledScreen).vexon$getFocusedSlot();
            if (focusedSlot != null && !focusedSlot.method_7677().method_7960()) {
               if (!focusedSlot.method_7677().method_31574(class_1802.field_8288)) {
                  this.lastSwappedSlotId = -1;
               } else if (!mc.field_1724.method_6079().method_31574(class_1802.field_8288)) {
                  if (focusedSlot.field_7874 != this.lastSwappedSlotId) {
                     int syncId = mc.field_1724.field_7512.field_7763;
                     mc.field_1761.method_2906(syncId, focusedSlot.field_7874, 40, class_1713.field_7791, mc.field_1724);
                     this.lastSwappedSlotId = focusedSlot.field_7874;
                  }
               }
            } else {
               this.lastSwappedSlotId = -1;
            }
         } else {
            this.lastSwappedSlotId = -1;
         }
      }
   }
}
