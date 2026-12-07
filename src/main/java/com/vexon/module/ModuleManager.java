package com.vexon.module;

import com.vexon.module.client.ClickGUIModule;
import com.vexon.module.client.ConfigShare;
import com.vexon.module.client.DiscordRPCModule;
import com.vexon.module.client.Friends;
import com.vexon.module.client.HUD;
import com.vexon.module.client.SpotifyHUD;
import com.vexon.module.combat.AnchorMacro;
import com.vexon.module.combat.AutoCrystal;
import com.vexon.module.combat.AutoDoubleHand;
import com.vexon.module.combat.AutoEat;
import com.vexon.module.combat.AutoInvTotem;
import com.vexon.module.combat.AutoTotem;
import com.vexon.module.combat.DoubleAnchor;
import com.vexon.module.combat.ElytraSwap;
import com.vexon.module.combat.Hitbox;
import com.vexon.module.combat.HoverTotem;
import com.vexon.module.combat.ShieldBreaker;
import com.vexon.module.combat.SpearSwap;
import com.vexon.module.combat.Triggerbot;
import com.vexon.module.donut.ActivityDebug;
import com.vexon.module.donut.AntiTrap;
import com.vexon.module.donut.BoneDropper;
import com.vexon.module.donut.ChunkFinder;
import com.vexon.module.donut.FakeRoles;
import com.vexon.module.donut.FakeStats;
import com.vexon.module.donut.RadiusDebug;
import com.vexon.module.donut.SpawnerProtect;
import com.vexon.module.misc.AutoLog;
import com.vexon.module.misc.AutoMine;
import com.vexon.module.misc.AutoRelog;
import com.vexon.module.misc.AutoRender;
import com.vexon.module.misc.AutoTPA;
import com.vexon.module.misc.AutoTool;
import com.vexon.module.misc.AutoWalk;
import com.vexon.module.misc.ChatMacro;
import com.vexon.module.misc.CoordSnapper;
import com.vexon.module.misc.FastPlace;
import com.vexon.module.misc.FreeLook;
import com.vexon.module.misc.HomeSetter;
import com.vexon.module.misc.NameProtect;
import com.vexon.module.misc.NameTags;
import com.vexon.module.misc.SkinChanger;
import com.vexon.module.misc.Sprint;
import com.vexon.module.misc.SwingSpeed;
import com.vexon.module.misc.TabDetector;
import com.vexon.module.misc.WeatherNotifier;
import com.vexon.module.render.AdminList;
import com.vexon.module.render.BlockESP;
import com.vexon.module.render.BlockNotifier;
import com.vexon.module.render.Freecam;
import com.vexon.module.render.FullBright;
import com.vexon.module.render.HoleESP;
import com.vexon.module.render.JumpCircles;
import com.vexon.module.render.LightDebug;
import com.vexon.module.render.MobESP;
import com.vexon.module.render.NoRender;
import com.vexon.module.render.PearlESP;
import com.vexon.module.render.PlayerESP;
import com.vexon.module.render.SUSFinder;
import com.vexon.module.render.SpawnerNotifier;
import com.vexon.module.render.StorageESP;
import com.vexon.module.render.TNTExplosionMarker;
import com.vexon.module.render.TuffChunkFinder;
import com.vexon.module.render.VexonDebug;
import com.vexon.module.setting.BlockSetSetting;
import com.vexon.module.setting.Setting;
import java.awt.Color;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Base64;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2596;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4587;
import net.minecraft.class_7923;

public class ModuleManager {
   public static final ModuleManager INSTANCE = new ModuleManager();
   private final List<Module> modules = new ArrayList();
   private boolean initialized = false;
   private boolean loadingConfig = false;

   public void init() {
      if (!this.initialized) {
         this.modules.add(new ClickGUIModule());
         this.modules.add(new HUD());
         this.modules.add(new SpotifyHUD());
         this.modules.add(new Friends());
         this.modules.add(new ConfigShare());
         this.modules.add(new SimpleModule("Elytra Swap", Category.COMBAT));
         this.modules.add(new AutoTotem());
         this.modules.add(new ShieldBreaker());
         this.modules.add(new AnchorMacro());
         this.modules.add(new SimpleModule("Mace Swap", Category.COMBAT));
         this.modules.add(new Triggerbot());
         this.modules.add(new HoverTotem());
         this.modules.add(new DoubleAnchor());
         this.modules.add(new AutoDoubleHand());
         this.modules.add(new AutoInvTotem());
         this.modules.add(new AutoCrystal());
         this.modules.add(new AutoEat());
         this.modules.add(new AutoRelog());
         this.modules.add(new Hitbox());
         this.modules.add(new SpearSwap());
         this.modules.add(new StorageESP());
         this.modules.add(new Freecam());
         this.modules.add(new BlockESP());
         this.modules.add(new BlockNotifier());
         this.modules.add(new FullBright());
         this.modules.add(new PlayerESP());
         this.modules.add(new HoleESP());
         this.modules.add(new MobESP());
         this.modules.add(new NoRender());
         this.modules.add(new ElytraSwap());
         this.modules.add(new JumpCircles());
         this.modules.add(new LightDebug());
         this.modules.add(new AutoRender());
         this.modules.add(new RadiusDebug());
         this.modules.add(new SpawnerNotifier());
         this.modules.add(new VexonDebug());
         this.modules.add(new SUSFinder());
         this.modules.add(new TuffChunkFinder());
         this.modules.add(new PearlESP());
         this.modules.add(new TNTExplosionMarker());
         this.modules.add(new SwingSpeed());
         this.modules.add(new NameTags());
         this.modules.add(new AutoTool());
         this.modules.add(new Sprint());
         this.modules.add(new NameProtect());
         this.modules.add(new FreeLook());
         this.modules.add(new SkinChanger());
         this.modules.add(new DiscordRPCModule());
         this.modules.add(new HomeSetter());
         this.modules.add(new WeatherNotifier());
         this.modules.add(new CoordSnapper());
         this.modules.add(new FastPlace());
         this.modules.add(new TabDetector());
         this.modules.add(new AutoLog());
         this.modules.add(new AutoTPA());
         this.modules.add(new ChatMacro());
         this.modules.add(new ChunkFinder());
         this.modules.add(new FakeRoles());
         this.modules.add(new AntiTrap());
         this.modules.add(new ActivityDebug());
         this.modules.add(new SpawnerProtect());
         this.modules.add(new FakeStats());
         this.modules.add(new BoneDropper());
         this.modules.add(new AdminList());
         this.modules.add(new AutoWalk());
         this.modules.add(new AutoMine());
         this.initialized = true;
         this.loadConfig();
      }
   }

   public void onSettingChanged() {
      if (this.initialized && !this.loadingConfig) {
         this.saveConfig();
      }
   }

   public void saveConfig() {
      if (this.initialized && !this.loadingConfig) {
         Path configPath = getConfigPath();
         this.saveConfigToPath(configPath);
      }
   }

   public void saveConfig(String name) {
      if (this.initialized && !this.loadingConfig) {
         Path configPath = class_310.method_1551().field_1697.toPath().resolve("vexon_config_" + name + ".txt");
         this.saveConfigToPath(configPath);
      }
   }

   private void saveConfigToPath(Path configPath) {
      try {
         Files.createDirectories(configPath.getParent());
         BufferedWriter writer = Files.newBufferedWriter(configPath, StandardCharsets.UTF_8);

         try {
            writer.write("XENON_CONFIG_V2");
            writer.newLine();

            for(Module module : this.modules) {
               writer.write("MODULE\t");
               writer.write(encodeConfig(module.getName()));
               writer.write(9);
               writer.write(Integer.toString(module.bindKey));
               writer.write(9);
               int var10000;
               if (module instanceof ActivatableModule activatable) {
                  var10000 = activatable.getActivationKey();
               } else {
                  var10000 = 0;
               }

               int activationKey = var10000;
               writer.write(Integer.toString(activationKey));
               writer.write(9);
               writer.write(Boolean.toString(module.enabled));
               writer.newLine();

               for(Setting<?> setting : module.getSettings()) {
                  String serialized = serializeSetting(setting);
                  if (serialized != null) {
                     writer.write("SETTING\t");
                     writer.write(encodeConfig(module.getName()));
                     writer.write(9);
                     writer.write(encodeConfig(setting.getName()));
                     writer.write(9);
                     writer.write(encodeConfig(serialized));
                     writer.newLine();
                  }
               }
            }

            for(HUD.HudElement hudElement : HUD.HudElement.values()) {
               int[] pos = HUD.getElementPos(hudElement);
               writer.write("HUDPOS\t");
               writer.write(hudElement.name());
               writer.write(9);
               writer.write(Integer.toString(pos[0]));
               writer.write(9);
               writer.write(Integer.toString(pos[1]));
               writer.newLine();
            }

            for(Module module : this.modules) {
               if (module instanceof BlockESP blockEsp) {
                  for(Map.Entry<class_2248, Color> entry : blockEsp.getBlockColors().entrySet()) {
                     class_2960 blockId = class_7923.field_41175.method_10221((class_2248)entry.getKey());
                     if (blockId != null) {
                        Color color = (Color)entry.getValue();
                        writer.write("BLOCKCOLOR\t");
                        writer.write(encodeConfig(blockId.toString()));
                        writer.write(9);
                        int var10001 = color.getRed();
                        writer.write(var10001 + "," + color.getGreen() + "," + color.getBlue() + "," + color.getAlpha());
                        writer.newLine();
                     }
                  }
               }
            }
         } catch (Throwable var11) {
            if (writer != null) {
               try {
                  writer.close();
               } catch (Throwable var10) {
                  var11.addSuppressed(var10);
               }
            }

            throw var11;
         }

         if (writer != null) {
            writer.close();
         }
      } catch (IOException var12) {
      }

   }

   public void loadConfig() {
      Path path = getConfigPath();
      this.loadConfigFromPath(path);
   }

   public void loadConfig(String name) {
      Path path = class_310.method_1551().field_1697.toPath().resolve("vexon_config_" + name + ".txt");
      this.loadConfigFromPath(path);
      this.saveConfig();
   }

   private void loadConfigFromPath(Path path) {
      if (Files.exists(path, new LinkOption[0])) {
         this.loadingConfig = true;

         try {
            for(String line : Files.readAllLines(path, StandardCharsets.UTF_8)) {
               if (line != null && !line.isBlank() && !"XENON_CONFIG_V2".equals(line)) {
                  if (line.startsWith("MODULE\t")) {
                     String[] parts = line.split("\t", 5);
                     if (parts.length >= 5) {
                        Module module = this.getModuleByName(decodeConfig(parts[1]));
                        if (module != null) {
                           try {
                              module.bindKey = Integer.parseInt(parts[2]);
                              if (module instanceof ActivatableModule) {
                                 ActivatableModule activatable = (ActivatableModule)module;
                                 activatable.setActivationKey(Integer.parseInt(parts[3]));
                              }

                              module.setEnabled(Boolean.parseBoolean(parts[4]));
                           } catch (Exception var22) {
                           }
                        }
                     }
                  } else if (!line.startsWith("SETTING\t")) {
                     if (line.startsWith("HUDPOS\t")) {
                        String[] parts = line.split("\t");
                        if (parts.length >= 4) {
                           try {
                              HUD.HudElement element = HUD.HudElement.valueOf(parts[1]);
                              HUD.setElementPos(element, Integer.parseInt(parts[2]), Integer.parseInt(parts[3]));
                           } catch (Exception var21) {
                           }
                        }
                     } else if (line.startsWith("BLOCKCOLOR\t")) {
                        String[] parts = line.split("\t");
                        if (parts.length >= 3) {
                           try {
                              class_2960 blockId = class_2960.method_12829(decodeConfig(parts[1]));
                              if (blockId != null) {
                                 class_2248 block = (class_2248)class_7923.field_41175.method_63535(blockId);
                                 if (block != null && block != class_2246.field_10124) {
                                    String[] rgba = parts[2].split(",");
                                    if (rgba.length >= 4) {
                                       Color color = new Color(Integer.parseInt(rgba[0].trim()), Integer.parseInt(rgba[1].trim()), Integer.parseInt(rgba[2].trim()), Integer.parseInt(rgba[3].trim()));

                                       for(Module module : this.modules) {
                                          if (module instanceof BlockESP) {
                                             BlockESP blockEsp = (BlockESP)module;
                                             Map<class_2248, Color> colors = blockEsp.getBlockColors();
                                             colors.put(block, color);
                                             blockEsp.setBlockColors(colors);
                                             break;
                                          }
                                       }
                                    }
                                 }
                              }
                           } catch (Exception var23) {
                           }
                        }
                     } else {
                        String[] legacyParts = line.split(":", 4);
                        if (legacyParts.length >= 2) {
                           Module module = this.getModuleByName(legacyParts[0]);
                           if (module != null) {
                              try {
                                 module.bindKey = Integer.parseInt(legacyParts[1]);
                                 if (legacyParts.length >= 3 && module instanceof ActivatableModule) {
                                    ActivatableModule activatable = (ActivatableModule)module;
                                    activatable.setActivationKey(Integer.parseInt(legacyParts[2]));
                                 }

                                 if (legacyParts.length >= 4) {
                                    module.setEnabled(Boolean.parseBoolean(legacyParts[3]));
                                 }
                              } catch (Exception var20) {
                              }
                           }
                        }
                     }
                  } else {
                     String[] parts = line.split("\t", 4);
                     if (parts.length >= 4) {
                        Module module = this.getModuleByName(decodeConfig(parts[1]));
                        if (module != null) {
                           String settingName = decodeConfig(parts[2]);
                           String rawValue = decodeConfig(parts[3]);
                           Setting<?> setting = null;

                           for(Setting<?> candidate : module.getSettings()) {
                              if (candidate.matchesName(settingName)) {
                                 setting = candidate;
                                 break;
                              }
                           }

                           if (setting != null) {
                              applySettingValue(setting, rawValue);
                           }
                        }
                     }
                  }
               }
            }
         } catch (IOException var24) {
         } finally {
            this.loadingConfig = false;
         }

      }
   }

   public static String serializeSetting(Setting<?> setting) {
      if (setting instanceof BlockSetSetting blockSetSetting) {
         StringBuilder builder = new StringBuilder();

         for(class_2248 block : blockSetSetting.getSelectedBlocks()) {
            class_2960 id = class_7923.field_41175.method_10221(block);
            if (id != null) {
               if (!builder.isEmpty()) {
                  builder.append(',');
               }

               builder.append(id);
            }
         }

         return builder.toString();
      } else {
         Object value = setting.getValue();
         if (value instanceof Boolean bool) {
            return Boolean.toString(bool);
         } else if (value instanceof Float f) {
            return Float.toString(f);
         } else if (value instanceof Integer i) {
            return Integer.toString(i);
         } else if (value instanceof Double d) {
            return Double.toString(d);
         } else if (value instanceof String s) {
            return s;
         } else if (value instanceof Color color) {
            int var10000 = color.getRed();
            return var10000 + "," + color.getGreen() + "," + color.getBlue() + "," + color.getAlpha();
         } else {
            return null;
         }
      }
   }

   public static void applySettingValue(Setting<?> setting, String rawValue) {
      try {
         if (setting instanceof BlockSetSetting blockSetSetting) {
            LinkedHashSet<class_2248> blocks = new LinkedHashSet();
            if (rawValue != null && !rawValue.isBlank()) {
               for(String part : rawValue.split(",")) {
                  part = part.trim();
                  if (!part.isEmpty()) {
                     class_2960 id = class_2960.method_12829(part);
                     if (id != null) {
                        class_2248 block = (class_2248)class_7923.field_41175.method_63535(id);
                        if (block != null) {
                           blocks.add(block);
                        }
                     }
                  }
               }
            }

            blockSetSetting.setValue(blocks);
            return;
         }

         Object value = setting.getValue();
         if (value instanceof Boolean) {
            setting.setValue(Boolean.parseBoolean(rawValue));
         } else if (value instanceof Float) {
            setting.setValue(Float.parseFloat(rawValue));
         } else if (value instanceof Integer) {
            setting.setValue(Math.round(Float.parseFloat(rawValue)));
         } else if (value instanceof Double) {
            setting.setValue(Double.parseDouble(rawValue));
         } else if (value instanceof String) {
            setting.setValue(rawValue);
         } else if (value instanceof Color) {
            String[] rgba = rawValue.split(",", 4);
            if (rgba.length == 4) {
               setting.setValue(new Color(Integer.parseInt(rgba[0]), Integer.parseInt(rgba[1]), Integer.parseInt(rgba[2]), Integer.parseInt(rgba[3])));
            }
         }
      } catch (Exception var10) {
      }

   }

   public boolean isLoadingConfig() {
      return this.loadingConfig;
   }

   public List<Module> getModules() {
      return this.modules;
   }

   public List<Module> getModulesInCategory(Category category) {
      ArrayList<Module> modulesInCategory = new ArrayList();

      for(Module module : this.modules) {
         if (module.getCategory() == category) {
            modulesInCategory.add(module);
         }
      }

      return modulesInCategory;
   }

   public Module getModuleByName(String name) {
      for(Module module : this.modules) {
         if (module.getName().equalsIgnoreCase(name)) {
            return module;
         }
      }

      return null;
   }

   public void onTick() {
      for(Module module : this.modules) {
         if (module.isEnabled()) {
            module.onTick();
         }
      }

   }

   public void onRender(class_4587 matrices, float tickDelta) {
      for(Module module : this.modules) {
         if (module.isEnabled()) {
            module.onRender(matrices, tickDelta);
         }
      }

   }

   public void onPacketReceive(class_2596<?> packet) {
      for(Module module : this.modules) {
         if (module.isEnabled()) {
            module.onPacketReceive(packet);
         }
      }

   }

   public boolean onPacketSend(class_2596<?> packet) {
      boolean cancelled = false;

      for(Module module : this.modules) {
         if (module.isEnabled()) {
            try {
               cancelled |= module.onPacketSend(packet);
            } catch (Exception var6) {
            }
         }
      }

      return cancelled;
   }

   private static Path getConfigPath() {
      return class_310.method_1551().field_1697.toPath().resolve("vexon_config.txt");
   }

   private static String encodeConfig(String value) {
      return Base64.getEncoder().encodeToString(value.getBytes(StandardCharsets.UTF_8));
   }

   private static String decodeConfig(String value) {
      if (value != null && !value.isEmpty()) {
         try {
            return new String(Base64.getDecoder().decode(value), StandardCharsets.UTF_8);
         } catch (IllegalArgumentException var2) {
            return value;
         }
      } else {
         return "";
      }
   }
}
