package com.vexon.module.combat;

import com.vexon.module.Category;
import com.vexon.module.Module;
import com.vexon.module.setting.Setting;

public final class Hitbox extends Module {
   public static Hitbox INSTANCE;
   public final Setting<Float> size = new Setting<Float>("Expand", 1.0F, 0.5F, 2.0F);

   public Hitbox() {
      super("Hitbox", Category.COMBAT);
      this.addSetting(this.size);
      INSTANCE = this;
   }
}
