package com.vexon.module.combat;

import com.vexon.module.Category;
import com.vexon.module.Module;
import com.vexon.module.setting.Setting;
import com.vexon.util.render.World3DRenderer;
import java.awt.Color;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.class_1923;
import net.minecraft.class_1944;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2680;
import net.minecraft.class_2818;
import net.minecraft.class_332;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import org.lwjgl.opengl.GL11;

public final class ElytraSwap extends Module {
   private final Setting<Float> simDistance = new Setting<Float>("Sim Distance", 7.0F, 1.0F, 32.0F);
   private final Setting<Float> minClusterSize = new Setting<Float>("Min Cluster Size", 14.0F, 1.0F, 20.0F);
   private final Setting<Boolean> chunkMark = new Setting<Boolean>("Chunk Mark", true);
   private final Setting<Color> chunkColor = new Setting<Color>("Chunk Color", new Color(180, 100, 255));
   private static ElytraSwap instance;
   private final Map<class_1923, Set<class_2338>> chunkClusters = new ConcurrentHashMap();
   private final Set<class_1923> markedChunks = ConcurrentHashMap.newKeySet();
   private int scanTickCounter;

   public ElytraSwap() {
      super("Amethyst ESP", Category.RENDER);
      this.addSetting(this.simDistance);
      this.addSetting(this.minClusterSize);
      this.addSetting(this.chunkMark);
      this.addSetting(this.chunkColor);
      instance = this;
   }

   public static ElytraSwap instance() {
      return instance;
   }

   public void onEnable() {
      this.chunkClusters.clear();
      this.markedChunks.clear();
      if (mc.field_1687 != null && mc.field_1724 != null) {
         class_1923 playerChunk = mc.field_1724.method_31476();
         int distance = ((Float)this.simDistance.getValue()).intValue();

         for(int chunkX = -distance; chunkX <= distance; ++chunkX) {
            for(int chunkZ = -distance; chunkZ <= distance; ++chunkZ) {
               class_2818 chunk = mc.field_1687.method_2935().method_12126(playerChunk.field_9181 + chunkX, playerChunk.field_9180 + chunkZ, false);
               if (chunk != null) {
                  this.scanChunk(chunk);
               }
            }
         }

      }
   }

   public void onDisable() {
      this.chunkClusters.clear();
      this.markedChunks.clear();
   }

   private void scanChunk(class_2818 chunk) {
      if (mc.field_1687 != null) {
         class_1923 chunkPos = chunk.method_12004();
         HashSet<class_2338> amethystBlocks = new HashSet();
         int startX = chunkPos.field_9181 << 4;
         int startZ = chunkPos.field_9180 << 4;

         for(int y = -64; y <= 70; ++y) {
            for(int x = 0; x < 16; ++x) {
               for(int z = 0; z < 16; ++z) {
                  class_2338 pos = new class_2338(startX + x, y, startZ + z);
                  if (y <= 50 && mc.field_1687.method_8314(class_1944.field_9282, pos) == 5 && isAmethystCluster(pos)) {
                     amethystBlocks.add(pos.method_10062());
                  }
               }
            }
         }

         if (amethystBlocks.size() >= ((Float)this.minClusterSize.getValue()).intValue()) {
            this.chunkClusters.put(chunkPos, amethystBlocks);
            this.markedChunks.add(chunkPos);
         } else {
            this.chunkClusters.remove(chunkPos);
            this.markedChunks.remove(chunkPos);
         }
      }
   }

   private static boolean isAmethystCluster(class_2338 pos) {
      for(int dx = -1; dx <= 1; ++dx) {
         for(int dy = -1; dy <= 1; ++dy) {
            for(int dz = -1; dz <= 1; ++dz) {
               class_2680 state = mc.field_1687.method_8320(pos.method_10069(dx, dy, dz));
               if (state.method_27852(class_2246.field_27161) || state.method_27852(class_2246.field_27162) || state.method_27852(class_2246.field_27163) || state.method_27852(class_2246.field_27164) || state.method_27852(class_2246.field_27160) || state.method_27852(class_2246.field_27159)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   public void onTick() {
      if (mc.field_1687 != null && mc.field_1724 != null) {
         if (++this.scanTickCounter % 40 == 0) {
            class_1923 playerChunk = mc.field_1724.method_31476();
            int distance = ((Float)this.simDistance.getValue()).intValue();

            for(int chunkX = -distance; chunkX <= distance; ++chunkX) {
               for(int chunkZ = -distance; chunkZ <= distance; ++chunkZ) {
                  class_2818 chunk = mc.field_1687.method_2935().method_12126(playerChunk.field_9181 + chunkX, playerChunk.field_9180 + chunkZ, false);
                  if (chunk != null) {
                     this.scanChunk(chunk);
                  }
               }
            }
         }

      }
   }

   public void onRender(class_4587 matrices, float tickDelta) {
      if (mc.field_1687 != null && mc.field_1724 != null && !this.chunkClusters.isEmpty()) {
         class_4184 camera = World3DRenderer.getCamera();
         if (camera != null) {
            class_243 cameraPos = World3DRenderer.getCameraPos(camera);
            World3DRenderer.getCameraForward(camera);
            World3DRenderer.getCameraRight(camera);
            Color renderColor = this.chunkColor.getValue();
            renderColor = new Color(renderColor.getRed(), renderColor.getGreen(), renderColor.getBlue(), Math.min(255, 200));
            matrices.method_22903();
            GL11.glDisable(2929);
            World3DRenderer.WorldBatch batch = World3DRenderer.beginWorldBatch(matrices);
            GL11.glDisable(2929);

            for(Map.Entry<class_1923, Set<class_2338>> entry : this.chunkClusters.entrySet()) {
               class_1923 chunkPos = (class_1923)entry.getKey();
               if (!((Set)entry.getValue()).isEmpty() && (Boolean)this.chunkMark.getValue()) {
                  double minX = (double)chunkPos.method_8326() - cameraPos.field_1352;
                  double minZ = (double)chunkPos.method_8328() - cameraPos.field_1350;
                  double maxX = (double)chunkPos.method_8327() - cameraPos.field_1352 + (double)1.0F;
                  double maxZ = (double)chunkPos.method_8329() - cameraPos.field_1350 + (double)1.0F;
                  double minY = (double)47.0F - cameraPos.field_1351;
                  double maxY = minY + 0.05;
                  batch.renderFilledBox(minX, minY, minZ, maxX, maxY, maxZ, renderColor);
               }
            }

            batch.flush();
            GL11.glEnable(2929);
            matrices.method_22909();
         }
      }
   }

   public static void onChunkData(int chunkX, int chunkZ) {
      if (instance != null && instance.isEnabled()) {
         class_2818 chunk = mc.field_1687.method_2935().method_12126(chunkX, chunkZ, false);
         if (chunk != null) {
            instance.scanChunk(chunk);
         }

      }
   }

   public static void onBlockUpdate(class_2338 pos, class_2680 state) {
      onChunkData(pos.method_10263() >> 4, pos.method_10260() >> 4);
   }

   public static void onParticle(String particleName, double x, double y, double z) {
   }

   public static void renderHud(class_332 context, float tickDelta) {
      if (instance != null && instance.isEnabled()) {
         context.method_51433(mc.field_1772, "§dAmethystESP: §f" + instance.chunkClusters.size() + " Geoden", 10, 10, -1, true);
      }
   }
}
