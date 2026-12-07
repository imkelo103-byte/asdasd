package com.vexon.module.donut;

import com.vexon.module.Category;
import com.vexon.module.Module;
import com.vexon.module.setting.Setting;
import java.util.ArrayList;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1297.class_5529;

public final class AntiTrap extends Module {
   private final Setting<Boolean> armorStands = new Setting<Boolean>("Armor Stands", true);
   private final Setting<Boolean> minecarts = new Setting<Boolean>("Minecarts", true);
   private final Setting<Boolean> chestMinecarts = new Setting<Boolean>("Chest Minecarts", true);
   private final Setting<Boolean> hopperMinecarts = new Setting<Boolean>("Hopper Minecarts", true);

   public AntiTrap() {
      super("AntiTrap", Category.VISUALS);
      this.addSetting(this.armorStands);
      this.addSetting(this.minecarts);
      this.addSetting(this.chestMinecarts);
      this.addSetting(this.hopperMinecarts);
   }

   public void onEnable() {
      this.removeTraps();
   }

   public void onTick() {
      this.removeTraps();
   }

   private void removeTraps() {
      if (mc.field_1687 != null) {
         ArrayList<class_1297> toRemove = new ArrayList();
         mc.field_1687.method_18112().forEach((entity) -> {
            if (entity != null) {
               class_1299<?> type = entity.method_5864();
               if (type != null) {
                  boolean shouldRemove = false;
                  if ((Boolean)this.armorStands.getValue() && type.equals(class_1299.field_6131)) {
                     shouldRemove = true;
                  } else if ((Boolean)this.minecarts.getValue() && type.equals(class_1299.field_6096)) {
                     shouldRemove = true;
                  } else if ((Boolean)this.chestMinecarts.getValue() && type.equals(class_1299.field_6126)) {
                     shouldRemove = true;
                  } else if ((Boolean)this.hopperMinecarts.getValue() && type.equals(class_1299.field_6058)) {
                     shouldRemove = true;
                  }

                  if (shouldRemove) {
                     toRemove.add(entity);
                  }

               }
            }
         });
         toRemove.forEach((entity) -> {
            if (!entity.method_31481()) {
               entity.method_5650(class_5529.field_26999);
            }

         });
      }
   }
}
