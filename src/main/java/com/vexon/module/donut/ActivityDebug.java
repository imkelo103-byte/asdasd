package com.vexon.module.donut;

import com.vexon.module.Category;
import com.vexon.module.Module;
import com.vexon.module.client.ClickGUIModule;
import com.vexon.module.setting.Setting;
import com.vexon.util.ToastNotificationManager;
import com.vexon.util.render.World3DRenderer;
import java.awt.Color;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_1923;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2596;
import net.minecraft.class_2626;
import net.minecraft.class_2637;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_4184;
import net.minecraft.class_4587;

public final class ActivityDebug extends Module {
   private static final Color HIGHLIGHT_FILL_COLOR = new Color(255, 220, 0, 180);
   private static final Color HIGHLIGHT_OUTLINE_COLOR = new Color(255, 220, 0, 255);
   private final Setting<Float> yLevel = new Setting<Float>("y-level", 16.0F, -64.0F, 320.0F);
   private final Setting<Boolean> notification = new Setting<Boolean>("Notification", false);
   private final Set<class_1923> trackedChunks = Collections.newSetFromMap(new ConcurrentHashMap());
   private final Map<Long, Long> lastNotificationTime = new ConcurrentHashMap();
   private final Map<Class<?>, List<Field>> doubleFieldsByClass = new ConcurrentHashMap();
   private final Map<Class<?>, List<Field>> objectFieldsByClass = new ConcurrentHashMap();
   private final Map<Class<?>, List<Field>> blockPosFieldsByClass = new ConcurrentHashMap();
   private final Map<Class<?>, List<Field>> vec3dFieldsByClass = new ConcurrentHashMap();
   private final ThreadLocal<Set<Integer>> visitedObjects = ThreadLocal.withInitial(() -> Collections.newSetFromMap(new ConcurrentHashMap()));

   public ActivityDebug() {
      super("ActivityDebug", Category.VISUALS);
      this.addSetting(this.yLevel);
      this.addSetting(this.notification);
   }

   public void onDisable() {
      this.trackedChunks.clear();
      this.lastNotificationTime.clear();
      this.doubleFieldsByClass.clear();
      this.objectFieldsByClass.clear();
      this.blockPosFieldsByClass.clear();
      this.vec3dFieldsByClass.clear();
   }

   public void onPacketReceive(class_2596<?> packet) {
      if (packet instanceof class_2637 chunkDelta) {
         chunkDelta.method_30621((pos, state) -> this.trackPosition((double)pos.method_10263(), (double)pos.method_10264(), (double)pos.method_10260()));
      } else if (packet instanceof class_2626 blockUpdate) {
         class_2338 blockPos = blockUpdate.method_11309();
         this.trackPosition((double)blockPos.method_10263(), (double)blockPos.method_10264(), (double)blockPos.method_10260());
      } else {
         ((Set)this.visitedObjects.get()).clear();
         this.scanPacket(packet, 0);
      }
   }

   private void scanPacket(Object object, int depth) {
      if (object != null && depth <= 3) {
         int identity = System.identityHashCode(object);
         if (((Set)this.visitedObjects.get()).add(identity)) {
            Class<?> clazz = object.getClass();
            this.blockPosFieldsByClass.computeIfAbsent(clazz, (c) -> findFields(c, class_2338.class));
            this.vec3dFieldsByClass.computeIfAbsent(clazz, (c) -> findFields(c, class_243.class));
            this.doubleFieldsByClass.computeIfAbsent(clazz, (c) -> findFields(c, Double.TYPE));
            this.objectFieldsByClass.computeIfAbsent(clazz, (c) -> {
               ArrayList<Field> fields = new ArrayList();

               for(Class<?> current = c; current != null && current != Object.class; current = current.getSuperclass()) {
                  for(Field field : current.getDeclaredFields()) {
                     if (!Modifier.isStatic(field.getModifiers()) && !field.getType().isPrimitive() && !field.getType().getName().startsWith("java.") && !field.getType().isEnum()) {
                        field.setAccessible(true);
                        fields.add(field);
                     }
                  }
               }

               return fields;
            });

            for(Field field : (List)this.blockPosFieldsByClass.get(clazz)) {
               try {
                  class_2338 blockPos = (class_2338)field.get(object);
                  if (blockPos != null) {
                     this.trackPosition((double)blockPos.method_10263(), (double)blockPos.method_10264(), (double)blockPos.method_10260());
                  }
               } catch (Exception var15) {
               }
            }

            for(Field field : (List)this.vec3dFieldsByClass.get(clazz)) {
               try {
                  class_243 vec = (class_243)field.get(object);
                  if (vec != null) {
                     this.trackPosition(vec.field_1352, vec.field_1351, vec.field_1350);
                  }
               } catch (Exception var14) {
               }
            }

            List<Field> doubleFields = (List)this.doubleFieldsByClass.get(clazz);
            if (doubleFields.size() >= 3) {
               try {
                  double x = ((Field)doubleFields.get(0)).getDouble(object);
                  double y = ((Field)doubleFields.get(1)).getDouble(object);
                  double z = ((Field)doubleFields.get(2)).getDouble(object);
                  if (Math.abs(x) < (double)3.0E7F && Math.abs(z) < (double)3.0E7F && y > (double)-2048.0F && y < (double)2048.0F) {
                     this.trackPosition(x, y, z);
                  }
               } catch (Exception var13) {
               }
            }

            for(Field field : (List)this.objectFieldsByClass.get(clazz)) {
               try {
                  Object nested = field.get(object);
                  if (nested != null) {
                     this.scanPacket(nested, depth + 1);
                  }
               } catch (Exception var12) {
               }
            }

         }
      }
   }

   private static List<Field> findFields(Class<?> clazz, Class<?> fieldType) {
      ArrayList<Field> fields;
      for(fields = new ArrayList(); clazz != null && clazz != Object.class; clazz = clazz.getSuperclass()) {
         for(Field field : clazz.getDeclaredFields()) {
            if (!Modifier.isStatic(field.getModifiers()) && field.getType() == fieldType) {
               field.setAccessible(true);
               fields.add(field);
            }
         }
      }

      return fields;
   }

   private void trackPosition(double x, double y, double z) {
      if (mc.field_1724 == null || !(mc.field_1724.method_23318() < (double)0.0F)) {
         class_1923 chunkPos = new class_1923((int)Math.floor(x) >> 4, (int)Math.floor(z) >> 4);
         if (y <= (double)(Float)this.yLevel.getValue() && this.trackedChunks.add(chunkPos)) {
            this.onNewChunk(chunkPos, y);
         }

      }
   }

   private void onNewChunk(class_1923 chunkPos, double y) {
      if ((Boolean)this.notification.getValue() && mc.field_1724 != null && mc.field_1687 != null) {
         long chunkKey = chunkPos.method_8324();
         long now = System.currentTimeMillis();
         long lastNotified = (Long)this.lastNotificationTime.getOrDefault(chunkKey, 0L);
         if (now - lastNotified >= 1250L) {
            this.lastNotificationTime.put(chunkKey, now);
            ToastNotificationManager.INSTANCE.push("Activity detected", "Chunk " + chunkPos.field_9181 + ", " + chunkPos.field_9180 + "  Y " + (int)Math.floor(y), new class_1799(class_1802.field_8251), ClickGUIModule.getAccentARGB());
            mc.field_1687.method_43128(mc.field_1724, mc.field_1724.method_23317(), mc.field_1724.method_23318(), mc.field_1724.method_23321(), class_3417.field_14627, class_3419.field_15250, 0.6F, 1.05F);
         }
      }
   }

   public void onRender(class_4587 matrices, float tickDelta) {
      if (mc.field_1687 != null) {
         class_4184 camera = World3DRenderer.getCamera();
         if (camera != null) {
            class_243 cameraPos = World3DRenderer.getCameraPos(camera);
            double renderY = Math.max((double)mc.field_1687.method_31607(), Math.min((double)57.0F, (double)mc.field_1687.method_31600()));
            World3DRenderer.WorldBatch batch = World3DRenderer.beginWorldBatch(matrices);

            for(class_1923 chunkPos : this.trackedChunks) {
               if (World3DRenderer.isWorldBoxVisible((double)chunkPos.method_8326(), (double)57.0F, (double)chunkPos.method_8328(), (double)chunkPos.method_8327(), 57.05, (double)chunkPos.method_8329())) {
                  double minX = (double)chunkPos.method_8326() - cameraPos.field_1352;
                  double minZ = (double)chunkPos.method_8328() - cameraPos.field_1350;
                  double minY = renderY - cameraPos.field_1351;
                  double maxX = minX + (double)16.0F;
                  double maxY = minY + 0.05;
                  double maxZ = minZ + (double)16.0F;
                  batch.renderFilledBox(minX, minY, minZ, maxX, maxY, maxZ, HIGHLIGHT_FILL_COLOR);
               }
            }

            batch.flush();
         }
      }
   }
}
