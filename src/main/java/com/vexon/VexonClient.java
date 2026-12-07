package com.vexon;

import com.vexon.gui.ClickGUI;
import com.vexon.module.ActivatableModule;
import com.vexon.module.Module;
import com.vexon.module.ModuleManager;
import com.vexon.module.client.HUD;
import com.vexon.module.client.SpotifyHUD;
import com.vexon.module.misc.NameTags;
import com.vexon.util.ToastNotificationManager;
import com.vexon.util.render.Render2DUtility;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.SimpleSynchronousResourceReloadListener;
import net.minecraft.class_11908;
import net.minecraft.class_2960;
import net.minecraft.class_304;
import net.minecraft.class_310;
import net.minecraft.class_3264;
import net.minecraft.class_3300;
import net.minecraft.class_437;
import net.minecraft.class_304.class_11900;
import net.minecraft.class_3675.class_307;
import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class VexonClient implements ClientModInitializer {
   public static final Logger LOGGER = LoggerFactory.getLogger("Vexon");
   /** @deprecated */
   @Deprecated
   public static final Logger a;
   private static class_304 menuKeyBinding;

   public static boolean matchesMenuKey(class_11908 input) {
      return menuKeyBinding != null && menuKeyBinding.method_1417(input);
   }

   public static void toggleClickGui() {
      class_310 client = class_310.method_1551();
      if (client != null) {
         client.execute(() -> {
            if (client.field_1755 instanceof ClickGUI) {
               client.method_1507((class_437)null);
            } else {
               ClickGUI.open();
            }
         });
      }
   }

   /** @deprecated */
   @Deprecated
   public static void a() {
      toggleClickGui();
   }

   public void onInitializeClient() {
      LOGGER.info("Initializing Vexon Client - Cracked by https://trillium.solutions");
      LOGGER.info("Initializing Vexon Client Modules");
      ModuleManager.INSTANCE.init();
      menuKeyBinding = KeyBindingHelper.registerKeyBinding(new class_304("key.vexon.toggle_menu", class_307.field_1668, 344, class_11900.method_74698(class_2960.method_60655("vexon", "general"))));

      try {
         this.registerShaderReloader();
      } catch (Throwable var2) {
         LOGGER.warn("Fabric API ResourceReloadListener not available: " + var2.getMessage());
      }

      HudRenderCallback.EVENT.register((HudRenderCallback)(context, tickCounter) -> {
         float tickDelta = tickCounter.method_60637(false);
         NameTags.renderHud(context, tickDelta);
         HUD.renderHud(context);
         SpotifyHUD.renderHud(context);
         ToastNotificationManager.INSTANCE.render(context);
      });
      ClientTickEvents.END_CLIENT_TICK.register((ClientTickEvents.EndTick)(client) -> {
         ModuleManager.INSTANCE.onTick();

         while(menuKeyBinding != null && menuKeyBinding.method_1436()) {
            toggleClickGui();
         }

         if (client.field_1755 == null && client.method_22683() != null) {
            for(Module module : ModuleManager.INSTANCE.getModules()) {
               ActivatableModule var10000;
               if (module instanceof ActivatableModule) {
                  ActivatableModule a = (ActivatableModule)module;
                  var10000 = a;
               } else {
                  var10000 = null;
               }

               ActivatableModule activatable = var10000;
               int bindKey = module.getBind();
               int activationKey = activatable != null ? activatable.getActivationKey() : 0;
               long windowHandle = client.method_22683().method_4490();
               if (bindKey != 0) {
                  try {
                     boolean bindHeld = GLFW.glfwGetKey(windowHandle, bindKey) == 1;
                     if (bindHeld && !module.wasBindPressed && activationKey != bindKey) {
                        module.onBindPressed();
                     }

                     module.wasBindPressed = bindHeld;
                  } catch (Exception var9) {
                  }
               }

               if (activatable != null && activationKey != 0) {
                  try {
                     boolean activationHeld = GLFW.glfwGetKey(windowHandle, activationKey) == 1;
                     if (activationHeld && !activatable.wasActivationKeyPressed) {
                        activatable.onActivationKeyPressed();
                     }

                     activatable.wasActivationKeyPressed = activationHeld;
                  } catch (Exception var10) {
                  }
               }
            }

         }
      });
   }

   private void registerShaderReloader() {
      ResourceManagerHelper.get(class_3264.field_14188).registerReloadListener(new SimpleSynchronousResourceReloadListener() {
         public class_2960 getFabricId() {
            return class_2960.method_60655("vexon", "render_shaders");
         }

         public void method_14491(class_3300 manager) {
            try {
               Render2DUtility.reinitializeShaders();
            } catch (Throwable var3) {
            }

         }
      });
   }

   public static int obfMethod01xhdcmr() {
      int x = 937;
      int y = 785;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodn6pem4m6() {
      int x = 92;
      int y = 718;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjba4y0m0() {
      int x = 909;
      int y = 239;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodke3x4deg() {
      int x = 57;
      int y = 0;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodpexgbn4v() {
      int x = 822;
      int y = 475;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8inbyd9e() {
      int x = 348;
      int y = 401;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxuuqe7xw() {
      int x = 897;
      int y = 309;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodnfjtunwj() {
      int x = 679;
      int y = 780;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfd31ny4d() {
      int x = 813;
      int y = 795;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddo8r0rrj() {
      int x = 783;
      int y = 386;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4a5y37fe() {
      int x = 292;
      int y = 558;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodp6yktmjz() {
      int x = 271;
      int y = 44;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8cmxca8f() {
      int x = 376;
      int y = 965;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodaib85uiw() {
      int x = 468;
      int y = 780;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodz6ga9mat() {
      int x = 61;
      int y = 607;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodja2qrv7x() {
      int x = 504;
      int y = 591;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhfhwbdmr() {
      int x = 408;
      int y = 322;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6qodqtx2() {
      int x = 895;
      int y = 509;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodozgzr26k() {
      int x = 840;
      int y = 531;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod21x4q3w7() {
      int x = 673;
      int y = 952;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodzqjeaoew() {
      int x = 253;
      int y = 159;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6o5vwqqm() {
      int x = 177;
      int y = 833;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodlvsutvdh() {
      int x = 581;
      int y = 460;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodl98enlwy() {
      int x = 54;
      int y = 3;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwvshrfuw() {
      int x = 380;
      int y = 417;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodl25tr0o2() {
      int x = 733;
      int y = 803;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodh89492hg() {
      int x = 195;
      int y = 710;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhlyyos4d() {
      int x = 244;
      int y = 857;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodp5dch39c() {
      int x = 789;
      int y = 449;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodzihinkea() {
      int x = 895;
      int y = 471;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodys3ci4cd() {
      int x = 300;
      int y = 183;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrn4hby7x() {
      int x = 494;
      int y = 778;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodi0eunc76() {
      int x = 288;
      int y = 583;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod7ou2n2pq() {
      int x = 599;
      int y = 36;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodnzqp01mx() {
      int x = 717;
      int y = 336;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodc89hot1n() {
      int x = 159;
      int y = 13;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodg0goawsp() {
      int x = 206;
      int y = 971;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod275zo810() {
      int x = 654;
      int y = 297;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodt6asojs3() {
      int x = 436;
      int y = 404;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod2vnnjh3a() {
      int x = 982;
      int y = 209;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmzr1u01g() {
      int x = 314;
      int y = 787;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcn6635k2() {
      int x = 558;
      int y = 87;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4o838s62() {
      int x = 620;
      int y = 645;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1g2c9q16() {
      int x = 408;
      int y = 846;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4i625pwv() {
      int x = 595;
      int y = 759;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4o694c7d() {
      int x = 718;
      int y = 94;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod9l5yq0sj() {
      int x = 636;
      int y = 356;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddo5fws5d() {
      int x = 211;
      int y = 793;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrribus0l() {
      int x = 744;
      int y = 875;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod5zel5kcm() {
      int x = 132;
      int y = 652;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrv2s2rvz() {
      int x = 195;
      int y = 243;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod05um5vjh() {
      int x = 562;
      int y = 673;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3120n5dj() {
      int x = 993;
      int y = 786;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8vvlzc0d() {
      int x = 107;
      int y = 245;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodu8owk73f() {
      int x = 695;
      int y = 865;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmm66nrin() {
      int x = 267;
      int y = 185;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6r0owe9r() {
      int x = 770;
      int y = 124;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodly1qah5m() {
      int x = 253;
      int y = 550;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcuv5wh55() {
      int x = 611;
      int y = 654;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodx60p3fbw() {
      int x = 207;
      int y = 422;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxl0cdxry() {
      int x = 971;
      int y = 327;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodq1foafx5() {
      int x = 409;
      int y = 524;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodlaq48mot() {
      int x = 636;
      int y = 681;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoda4d79i8p() {
      int x = 961;
      int y = 370;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwifknr0a() {
      int x = 719;
      int y = 204;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodisnahc8d() {
      int x = 563;
      int y = 496;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoduxy9qgr0() {
      int x = 961;
      int y = 471;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfb6tnzjs() {
      int x = 352;
      int y = 421;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodbvmljzd3() {
      int x = 232;
      int y = 55;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodlhzhw4zb() {
      int x = 307;
      int y = 284;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodw1jmy6kq() {
      int x = 956;
      int y = 908;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodtfaqrm9l() {
      int x = 758;
      int y = 76;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodc9j2i22u() {
      int x = 615;
      int y = 698;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodx6zqwok7() {
      int x = 589;
      int y = 977;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodpekufo3t() {
      int x = 746;
      int y = 152;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodg1u9mp7u() {
      int x = 349;
      int y = 31;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodsa57yxwz() {
      int x = 476;
      int y = 958;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodifgw7z4l() {
      int x = 361;
      int y = 959;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjdz5vl8t() {
      int x = 110;
      int y = 438;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfk1xujyt() {
      int x = 317;
      int y = 365;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwocpvxv7() {
      int x = 658;
      int y = 447;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodup3fcl1s() {
      int x = 884;
      int y = 515;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodza7htkrj() {
      int x = 737;
      int y = 119;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodx26f6ad5() {
      int x = 562;
      int y = 950;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmaa9pyiq() {
      int x = 332;
      int y = 204;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhhoa1adl() {
      int x = 264;
      int y = 581;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodi5yrdya3() {
      int x = 556;
      int y = 914;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod25panwi9() {
      int x = 299;
      int y = 425;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxp76j3ln() {
      int x = 221;
      int y = 680;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcz5stjyz() {
      int x = 181;
      int y = 861;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqt6iox5t() {
      int x = 320;
      int y = 775;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodkfdn4mbp() {
      int x = 761;
      int y = 432;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodkt1cc5mp() {
      int x = 650;
      int y = 875;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod7loyyc21() {
      int x = 525;
      int y = 496;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod2t7gpy9q() {
      int x = 191;
      int y = 112;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddo16h81h() {
      int x = 983;
      int y = 788;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgcu9zb18() {
      int x = 231;
      int y = 126;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod2wv5hwaf() {
      int x = 118;
      int y = 444;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodpvgw4ghl() {
      int x = 948;
      int y = 167;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod94ol5xi9() {
      int x = 236;
      int y = 144;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1lvbszm8() {
      int x = 309;
      int y = 384;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodbhq49242() {
      int x = 572;
      int y = 504;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqsa492w5() {
      int x = 197;
      int y = 204;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodz9ra8lgg() {
      int x = 922;
      int y = 920;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmld9gco2() {
      int x = 168;
      int y = 316;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8aktw3g9() {
      int x = 584;
      int y = 508;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddzdui3u8() {
      int x = 510;
      int y = 641;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfgrxb1w5() {
      int x = 223;
      int y = 505;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfs1zp5wb() {
      int x = 661;
      int y = 47;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodlrl41ga9() {
      int x = 992;
      int y = 186;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodg06oyam2() {
      int x = 448;
      int y = 704;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod06gvt8gs() {
      int x = 721;
      int y = 962;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodbloiyitm() {
      int x = 926;
      int y = 304;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqw5per1g() {
      int x = 570;
      int y = 746;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod21hu97jk() {
      int x = 739;
      int y = 540;
      return x > y ? x + y : x - y;
   }

   public static int obfMethododmuzfva() {
      int x = 367;
      int y = 516;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4nbad094() {
      int x = 99;
      int y = 68;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodn1lks75c() {
      int x = 540;
      int y = 260;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodc08ija3y() {
      int x = 907;
      int y = 19;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddqmdpo30() {
      int x = 21;
      int y = 21;
      return x > y ? x + y : x - y;
   }

   public static int obfMethode1nk7g6v() {
      int x = 728;
      int y = 279;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoduki229gl() {
      int x = 746;
      int y = 69;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodn0in2tkb() {
      int x = 75;
      int y = 302;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodprq0nsku() {
      int x = 404;
      int y = 189;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod5ibv6x7n() {
      int x = 733;
      int y = 903;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodi8bqxz3j() {
      int x = 766;
      int y = 630;
      return x > y ? x + y : x - y;
   }

   public static int obfMethode44xk4yl() {
      int x = 108;
      int y = 582;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoduik5nw81() {
      int x = 369;
      int y = 443;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodai5yi6op() {
      int x = 515;
      int y = 447;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodtgqrqzmt() {
      int x = 181;
      int y = 644;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodls3r5rv0() {
      int x = 94;
      int y = 12;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodp8wp3wvd() {
      int x = 859;
      int y = 533;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3j8cu7tt() {
      int x = 979;
      int y = 112;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodawd329uk() {
      int x = 585;
      int y = 666;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4o3mqp0s() {
      int x = 824;
      int y = 264;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodigwhisph() {
      int x = 151;
      int y = 278;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhyuocfv2() {
      int x = 416;
      int y = 331;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodk0unfcww() {
      int x = 602;
      int y = 749;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrgj7qxrg() {
      int x = 883;
      int y = 942;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod41ws3dpe() {
      int x = 920;
      int y = 969;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodx1j8rr7e() {
      int x = 682;
      int y = 929;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcycehrmb() {
      int x = 625;
      int y = 851;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoduske5csv() {
      int x = 851;
      int y = 663;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvc1s8l8u() {
      int x = 57;
      int y = 939;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodkit1f6bn() {
      int x = 940;
      int y = 474;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcvk6rj4d() {
      int x = 136;
      int y = 886;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodj3pa38mn() {
      int x = 491;
      int y = 521;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodw31we8c8() {
      int x = 680;
      int y = 618;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4y9w7csg() {
      int x = 624;
      int y = 777;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjjzp7k8h() {
      int x = 99;
      int y = 350;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodkjt6ytav() {
      int x = 534;
      int y = 752;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwpop6l1u() {
      int x = 497;
      int y = 802;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoda09bzqjc() {
      int x = 453;
      int y = 808;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodn0nlw0u6() {
      int x = 19;
      int y = 822;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodz90plj0t() {
      int x = 680;
      int y = 251;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvnedi5mn() {
      int x = 272;
      int y = 514;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod2j38bf2z() {
      int x = 971;
      int y = 898;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod5ugohc0g() {
      int x = 493;
      int y = 456;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8ri6f9bj() {
      int x = 256;
      int y = 147;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod5qqlgerb() {
      int x = 863;
      int y = 239;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodzgs5j3x8() {
      int x = 248;
      int y = 763;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod9fpfia0v() {
      int x = 643;
      int y = 442;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvawlfs5y() {
      int x = 77;
      int y = 913;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod16nyr6f2() {
      int x = 634;
      int y = 157;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod07z764sn() {
      int x = 44;
      int y = 232;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgy5aixkj() {
      int x = 515;
      int y = 359;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodu47pmylq() {
      int x = 744;
      int y = 416;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodnq33qmck() {
      int x = 349;
      int y = 953;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0ie90y8q() {
      int x = 688;
      int y = 31;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodh9lkd00m() {
      int x = 689;
      int y = 325;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgjyu9e0r() {
      int x = 598;
      int y = 129;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddcqjuv9a() {
      int x = 601;
      int y = 260;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod48v9emlr() {
      int x = 718;
      int y = 111;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodzryvxenx() {
      int x = 546;
      int y = 790;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodbdcts4gy() {
      int x = 161;
      int y = 487;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddbqfum46() {
      int x = 756;
      int y = 675;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodw7m9r584() {
      int x = 338;
      int y = 171;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodb1jrckfh() {
      int x = 29;
      int y = 891;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodno89dxqf() {
      int x = 862;
      int y = 355;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod9s9sh8hj() {
      int x = 582;
      int y = 691;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhe1jdlz7() {
      int x = 824;
      int y = 176;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodb9msv2ui() {
      int x = 396;
      int y = 441;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6y27jtus() {
      int x = 351;
      int y = 964;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodknsuool7() {
      int x = 315;
      int y = 829;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodn6qlzje4() {
      int x = 93;
      int y = 134;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4u7yvsci() {
      int x = 972;
      int y = 522;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwcdvjbfs() {
      int x = 258;
      int y = 639;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodzh3ge2h2() {
      int x = 137;
      int y = 76;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodq2wxcfj6() {
      int x = 111;
      int y = 423;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodv1rreucq() {
      int x = 9;
      int y = 13;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodo0991jga() {
      int x = 975;
      int y = 960;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfg1sgx11() {
      int x = 572;
      int y = 183;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodc70nphp4() {
      int x = 822;
      int y = 327;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodoztmc0xs() {
      int x = 472;
      int y = 764;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodh2yoglmp() {
      int x = 890;
      int y = 660;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoda6ubfbn3() {
      int x = 684;
      int y = 195;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6ck9u2a3() {
      int x = 75;
      int y = 886;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcipo5gt2() {
      int x = 766;
      int y = 178;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodesdaa266() {
      int x = 105;
      int y = 534;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodg4rbabtf() {
      int x = 220;
      int y = 486;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodbp36c1nz() {
      int x = 145;
      int y = 188;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwt6tz4i8() {
      int x = 640;
      int y = 147;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwytxb5ce() {
      int x = 668;
      int y = 964;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0ngkyn5x() {
      int x = 893;
      int y = 877;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodl2xmo3i3() {
      int x = 593;
      int y = 222;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoda68sj2nl() {
      int x = 538;
      int y = 603;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwdgw6vr7() {
      int x = 819;
      int y = 653;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodpkcvgr77() {
      int x = 352;
      int y = 603;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodo8uurjb3() {
      int x = 664;
      int y = 953;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwx3v1muy() {
      int x = 725;
      int y = 118;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod98nctl9c() {
      int x = 216;
      int y = 886;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodaxu8ltg8() {
      int x = 872;
      int y = 942;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodkow0z2mr() {
      int x = 614;
      int y = 508;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodr1d9rwah() {
      int x = 67;
      int y = 286;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodiekz34im() {
      int x = 788;
      int y = 615;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfy4r1yuw() {
      int x = 330;
      int y = 880;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddbelce74() {
      int x = 380;
      int y = 557;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodp9xuradu() {
      int x = 81;
      int y = 767;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodurqm0sm2() {
      int x = 597;
      int y = 220;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwx0znaxg() {
      int x = 794;
      int y = 565;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodijz8dert() {
      int x = 60;
      int y = 859;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhk1pm37q() {
      int x = 531;
      int y = 397;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodm4gxb78i() {
      int x = 394;
      int y = 290;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodb4414otm() {
      int x = 570;
      int y = 332;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwyv6pm56() {
      int x = 866;
      int y = 354;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodz7z5xoig() {
      int x = 442;
      int y = 516;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodlsbdjlkb() {
      int x = 306;
      int y = 190;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod9mhpq0te() {
      int x = 444;
      int y = 276;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodkre3m1l8() {
      int x = 457;
      int y = 618;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodil5gls8r() {
      int x = 507;
      int y = 516;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddmdoojao() {
      int x = 512;
      int y = 647;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodapwq6eab() {
      int x = 843;
      int y = 76;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod9ncdf81x() {
      int x = 254;
      int y = 355;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmj3k5gj0() {
      int x = 909;
      int y = 896;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodavfl0o4l() {
      int x = 946;
      int y = 794;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxpzwkaqh() {
      int x = 391;
      int y = 626;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodok0x36qj() {
      int x = 483;
      int y = 846;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodixyio1qp() {
      int x = 184;
      int y = 717;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodors3rtn9() {
      int x = 780;
      int y = 641;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfb9n0kbt() {
      int x = 893;
      int y = 492;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwb0tx5tb() {
      int x = 649;
      int y = 264;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6hzvsrju() {
      int x = 788;
      int y = 615;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1bn4wvss() {
      int x = 637;
      int y = 116;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodn4mjw7nz() {
      int x = 913;
      int y = 829;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqstfeiy8() {
      int x = 306;
      int y = 130;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodn0jaurdp() {
      int x = 222;
      int y = 527;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod48w4m39c() {
      int x = 867;
      int y = 836;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfmc1gl6r() {
      int x = 698;
      int y = 579;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvqgk4dsh() {
      int x = 158;
      int y = 981;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod94ehjstc() {
      int x = 748;
      int y = 979;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodppt22hgc() {
      int x = 652;
      int y = 330;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhy2ghjfv() {
      int x = 751;
      int y = 956;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfysfu9w1() {
      int x = 840;
      int y = 802;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjihcjttd() {
      int x = 538;
      int y = 51;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0phdr0hw() {
      int x = 177;
      int y = 931;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod2hukarwf() {
      int x = 260;
      int y = 452;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8jwpihq6() {
      int x = 409;
      int y = 836;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodm0r6ti4x() {
      int x = 174;
      int y = 393;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod7f9eylv1() {
      int x = 218;
      int y = 317;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3pvvega7() {
      int x = 309;
      int y = 475;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6fyqovrz() {
      int x = 993;
      int y = 987;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodw014xlgs() {
      int x = 819;
      int y = 717;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod94r5kvaw() {
      int x = 194;
      int y = 755;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodzzhj28bm() {
      int x = 147;
      int y = 31;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxon3b9r4() {
      int x = 306;
      int y = 578;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodd65e6m95() {
      int x = 328;
      int y = 403;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodtf6dt18r() {
      int x = 766;
      int y = 757;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodtgejzlwr() {
      int x = 759;
      int y = 82;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodg89k5ywy() {
      int x = 272;
      int y = 663;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod9ul2n26z() {
      int x = 855;
      int y = 441;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod34gscbh6() {
      int x = 532;
      int y = 855;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgkf114dq() {
      int x = 50;
      int y = 403;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6vr37usg() {
      int x = 756;
      int y = 45;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1q40qu01() {
      int x = 569;
      int y = 925;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodw1mh7k32() {
      int x = 241;
      int y = 283;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodeveb0zy1() {
      int x = 335;
      int y = 838;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod99zhqyl0() {
      int x = 510;
      int y = 639;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0612n07j() {
      int x = 73;
      int y = 871;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1kemlti7() {
      int x = 261;
      int y = 483;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodulwcnhdv() {
      int x = 254;
      int y = 580;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoda93l8vcs() {
      int x = 666;
      int y = 449;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4216tbbu() {
      int x = 331;
      int y = 419;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodq0x7fig5() {
      int x = 962;
      int y = 514;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodlsrbho29() {
      int x = 19;
      int y = 587;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodsft4lmin() {
      int x = 995;
      int y = 292;
      return x > y ? x + y : x - y;
   }

   public static int obfMethods8uaudnm() {
      int x = 160;
      int y = 169;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodp2fm90v5() {
      int x = 154;
      int y = 394;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodlbgq6wuc() {
      int x = 19;
      int y = 862;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8koj6r7b() {
      int x = 842;
      int y = 7;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodbfv7cck0() {
      int x = 145;
      int y = 598;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodztx3yq14() {
      int x = 270;
      int y = 109;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodsf47u1eu() {
      int x = 632;
      int y = 92;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodoxafsssc() {
      int x = 642;
      int y = 887;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod08d5hdkb() {
      int x = 908;
      int y = 845;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0jf916bz() {
      int x = 354;
      int y = 342;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhu6idu6i() {
      int x = 774;
      int y = 572;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1mzjp4v4() {
      int x = 61;
      int y = 364;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodt2ud4f92() {
      int x = 372;
      int y = 468;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodf020o0hh() {
      int x = 479;
      int y = 939;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcyu23vlr() {
      int x = 128;
      int y = 321;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8w96sbxj() {
      int x = 558;
      int y = 648;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodp3oggctn() {
      int x = 380;
      int y = 674;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0ua57x6l() {
      int x = 888;
      int y = 410;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodd0gnj6v3() {
      int x = 496;
      int y = 953;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodi93dwgdx() {
      int x = 435;
      int y = 214;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodkqe56k2f() {
      int x = 104;
      int y = 288;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod744y2v4x() {
      int x = 576;
      int y = 94;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodc0e80ney() {
      int x = 258;
      int y = 962;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodbw3vcoy8() {
      int x = 787;
      int y = 193;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodj1smqux4() {
      int x = 522;
      int y = 156;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodx8v7yex7() {
      int x = 254;
      int y = 464;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrcvytw8p() {
      int x = 238;
      int y = 670;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodennavjos() {
      int x = 514;
      int y = 808;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwugpdbek() {
      int x = 331;
      int y = 454;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4ympwvk0() {
      int x = 375;
      int y = 799;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod431co1c3() {
      int x = 26;
      int y = 325;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod7nha5l1i() {
      int x = 527;
      int y = 546;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvgab9fir() {
      int x = 523;
      int y = 131;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodkzzoox4n() {
      int x = 864;
      int y = 319;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8gu9byes() {
      int x = 521;
      int y = 440;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhtdu8odn() {
      int x = 60;
      int y = 49;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodezkssr7k() {
      int x = 2;
      int y = 625;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod5d4y7wtb() {
      int x = 868;
      int y = 93;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod29ek5sxj() {
      int x = 38;
      int y = 499;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqt1lzn2u() {
      int x = 70;
      int y = 927;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3vzg74ia() {
      int x = 635;
      int y = 593;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodnuwgsxid() {
      int x = 11;
      int y = 894;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodh7y94ge3() {
      int x = 723;
      int y = 559;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodre4atvi7() {
      int x = 788;
      int y = 894;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodpolj8dur() {
      int x = 907;
      int y = 475;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod2nq88c67() {
      int x = 278;
      int y = 675;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvw295vc2() {
      int x = 30;
      int y = 500;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodr42x7yna() {
      int x = 330;
      int y = 560;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgl3kxlnb() {
      int x = 496;
      int y = 562;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddfkf6ihz() {
      int x = 500;
      int y = 322;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod495mmrs6() {
      int x = 187;
      int y = 717;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodlje8n3lo() {
      int x = 930;
      int y = 63;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodd7gr4n89() {
      int x = 653;
      int y = 797;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodybjcy0zc() {
      int x = 535;
      int y = 110;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodkqrgdb3f() {
      int x = 331;
      int y = 648;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhfrwqy7z() {
      int x = 971;
      int y = 92;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod7s57nxgs() {
      int x = 909;
      int y = 255;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodo664r5ve() {
      int x = 262;
      int y = 773;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3g0x0k38() {
      int x = 231;
      int y = 264;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod2bci42mn() {
      int x = 182;
      int y = 65;
      return x > y ? x + y : x - y;
   }

   public static int obfMethode83tfiu6() {
      int x = 26;
      int y = 750;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3wsgdbxi() {
      int x = 108;
      int y = 953;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodoja9kom9() {
      int x = 409;
      int y = 470;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodc61hr35s() {
      int x = 914;
      int y = 859;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodm1yp3cfh() {
      int x = 930;
      int y = 391;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodb4wnkkjk() {
      int x = 661;
      int y = 449;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3quagadf() {
      int x = 258;
      int y = 391;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqf86k4so() {
      int x = 25;
      int y = 106;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfqatgtoq() {
      int x = 793;
      int y = 557;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodkkr0jltm() {
      int x = 852;
      int y = 418;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqramorfh() {
      int x = 930;
      int y = 856;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodte7gzna8() {
      int x = 108;
      int y = 205;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4g0uy6ga() {
      int x = 49;
      int y = 795;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxbo30vfr() {
      int x = 959;
      int y = 9;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1e94ut92() {
      int x = 712;
      int y = 316;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodob46fvsc() {
      int x = 146;
      int y = 762;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodbcn6o2tt() {
      int x = 67;
      int y = 568;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodk5rfvnam() {
      int x = 498;
      int y = 779;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod61hptpkc() {
      int x = 153;
      int y = 426;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcxhw1ksm() {
      int x = 326;
      int y = 902;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoda3va2fmj() {
      int x = 84;
      int y = 647;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodf4xt4hey() {
      int x = 690;
      int y = 84;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0qrk1rbr() {
      int x = 745;
      int y = 349;
      return x > y ? x + y : x - y;
   }

   public static int obfMethods912nowz() {
      int x = 469;
      int y = 841;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxxp4gph8() {
      int x = 715;
      int y = 137;
      return x > y ? x + y : x - y;
   }

   public static int obfMethody4yc9z1m() {
      int x = 560;
      int y = 356;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod2uxdlo7x() {
      int x = 325;
      int y = 433;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8qn44gub() {
      int x = 543;
      int y = 294;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod550n838o() {
      int x = 190;
      int y = 94;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodlei1sv7h() {
      int x = 737;
      int y = 543;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1ix44iur() {
      int x = 898;
      int y = 155;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3inuik2j() {
      int x = 714;
      int y = 796;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddzny1i0f() {
      int x = 224;
      int y = 222;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodujfa12dr() {
      int x = 401;
      int y = 537;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodahdecf6d() {
      int x = 294;
      int y = 26;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodl3q0a2df() {
      int x = 110;
      int y = 269;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodv4dbdprs() {
      int x = 27;
      int y = 64;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqzsi87qr() {
      int x = 809;
      int y = 943;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodu0w55lfd() {
      int x = 438;
      int y = 564;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0mfzff65() {
      int x = 843;
      int y = 698;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmhuws9bb() {
      int x = 799;
      int y = 788;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1ri58ek3() {
      int x = 919;
      int y = 897;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod2nuhq2t8() {
      int x = 16;
      int y = 163;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjki3x79c() {
      int x = 959;
      int y = 608;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodyukirdpu() {
      int x = 488;
      int y = 709;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodly40e71e() {
      int x = 72;
      int y = 137;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqn1fys31() {
      int x = 308;
      int y = 296;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodu2myvw1q() {
      int x = 298;
      int y = 375;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1xlsrqx8() {
      int x = 286;
      int y = 90;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvvryhgv4() {
      int x = 314;
      int y = 346;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodim96u9i2() {
      int x = 861;
      int y = 381;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6rbp6o0v() {
      int x = 805;
      int y = 670;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcka5czhd() {
      int x = 152;
      int y = 34;
      return x > y ? x + y : x - y;
   }

   public static int obfMethode30g698q() {
      int x = 250;
      int y = 398;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodq4vsu5u2() {
      int x = 399;
      int y = 531;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddlbmroga() {
      int x = 394;
      int y = 626;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrnqeai36() {
      int x = 637;
      int y = 965;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodsmqml3mn() {
      int x = 839;
      int y = 108;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodoark59cd() {
      int x = 701;
      int y = 789;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcu3x3rxk() {
      int x = 641;
      int y = 835;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddlgr2uc9() {
      int x = 304;
      int y = 811;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodtd8cg7sx() {
      int x = 655;
      int y = 210;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod9x2fav7k() {
      int x = 377;
      int y = 210;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgio3o8qz() {
      int x = 275;
      int y = 921;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodh003qyd1() {
      int x = 389;
      int y = 299;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod382pbcyc() {
      int x = 514;
      int y = 43;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrsmppl9w() {
      int x = 335;
      int y = 609;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodasnjlzfx() {
      int x = 556;
      int y = 134;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod7l4jct2b() {
      int x = 927;
      int y = 990;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodtghzpp67() {
      int x = 152;
      int y = 701;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhtoejiho() {
      int x = 960;
      int y = 772;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod65ozofd4() {
      int x = 76;
      int y = 310;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjkh7xa9s() {
      int x = 582;
      int y = 163;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoda53995tp() {
      int x = 301;
      int y = 148;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodm2d9y0mj() {
      int x = 473;
      int y = 488;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodoy3j47ql() {
      int x = 157;
      int y = 525;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3i94w3f9() {
      int x = 549;
      int y = 387;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodzlij1h5j() {
      int x = 412;
      int y = 808;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoda0wqbss3() {
      int x = 186;
      int y = 797;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodneu6gdxf() {
      int x = 135;
      int y = 9;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0oiv2qd2() {
      int x = 18;
      int y = 56;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcjnh23gm() {
      int x = 273;
      int y = 381;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhhd899l3() {
      int x = 617;
      int y = 583;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod19xx5mpo() {
      int x = 180;
      int y = 846;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod55p5el9v() {
      int x = 936;
      int y = 784;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodnwftu99o() {
      int x = 804;
      int y = 644;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodukfxoqhr() {
      int x = 766;
      int y = 822;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvoc4209t() {
      int x = 226;
      int y = 124;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodg99sz54t() {
      int x = 953;
      int y = 715;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvjv08xnd() {
      int x = 136;
      int y = 393;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmm2oqi4a() {
      int x = 38;
      int y = 640;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodl4l1m4vs() {
      int x = 607;
      int y = 612;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodsgll8wks() {
      int x = 439;
      int y = 552;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4ilvnspm() {
      int x = 465;
      int y = 205;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodkelm5fhm() {
      int x = 332;
      int y = 59;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod52xpi28n() {
      int x = 694;
      int y = 228;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodyr5qyazi() {
      int x = 192;
      int y = 832;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodh5ld9zm9() {
      int x = 865;
      int y = 540;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodlv27mo0j() {
      int x = 752;
      int y = 846;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoduzzn87dm() {
      int x = 107;
      int y = 687;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodr8475ary() {
      int x = 333;
      int y = 47;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxmbjavsf() {
      int x = 222;
      int y = 415;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodigp66790() {
      int x = 680;
      int y = 109;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodtx6n0ikq() {
      int x = 511;
      int y = 286;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodx0e6c1ra() {
      int x = 459;
      int y = 573;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodorajp2m9() {
      int x = 439;
      int y = 779;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8jy9ungd() {
      int x = 163;
      int y = 932;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjtvkjvqn() {
      int x = 165;
      int y = 819;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodzs6yskap() {
      int x = 637;
      int y = 491;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1azpuwcz() {
      int x = 866;
      int y = 232;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodknxvqaxs() {
      int x = 880;
      int y = 187;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodg6v3wyyp() {
      int x = 630;
      int y = 146;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgqd8351b() {
      int x = 856;
      int y = 225;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodpcjwrt6b() {
      int x = 810;
      int y = 11;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod5a2b7csx() {
      int x = 817;
      int y = 407;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodppfwk1jh() {
      int x = 48;
      int y = 249;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodnikgrozc() {
      int x = 971;
      int y = 158;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodohi20ill() {
      int x = 87;
      int y = 421;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1bicjcmj() {
      int x = 936;
      int y = 972;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqfrv62xe() {
      int x = 37;
      int y = 337;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxcgavium() {
      int x = 836;
      int y = 116;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodz2t3isuf() {
      int x = 994;
      int y = 164;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodx0zomppx() {
      int x = 284;
      int y = 621;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmuw8jhqr() {
      int x = 451;
      int y = 644;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodf0skfuqk() {
      int x = 45;
      int y = 830;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod62r0y0j9() {
      int x = 408;
      int y = 310;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrz6utcp2() {
      int x = 339;
      int y = 140;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4mz4c4ti() {
      int x = 767;
      int y = 566;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6qhcc6c5() {
      int x = 619;
      int y = 427;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcpm0u4do() {
      int x = 368;
      int y = 960;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodactcj4h1() {
      int x = 607;
      int y = 451;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6mg4i24e() {
      int x = 392;
      int y = 587;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcjgnnehh() {
      int x = 514;
      int y = 293;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodplnmicwf() {
      int x = 383;
      int y = 331;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod36guy34a() {
      int x = 133;
      int y = 872;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod7wwttg5n() {
      int x = 779;
      int y = 589;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodyfo7zsdh() {
      int x = 674;
      int y = 161;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodoyiqfmdk() {
      int x = 820;
      int y = 438;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodpu5t25ys() {
      int x = 665;
      int y = 573;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3evmfush() {
      int x = 256;
      int y = 367;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodx9kqbjhf() {
      int x = 264;
      int y = 330;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgr9vhy1a() {
      int x = 447;
      int y = 771;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodpn0bsfk9() {
      int x = 422;
      int y = 986;
      return x > y ? x + y : x - y;
   }

   public static int obfMethods61jxb0r() {
      int x = 547;
      int y = 309;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodm4lb9w4d() {
      int x = 505;
      int y = 311;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodif6j1tpp() {
      int x = 26;
      int y = 53;
      return x > y ? x + y : x - y;
   }

   public static int obfMethode0s2ozxf() {
      int x = 765;
      int y = 576;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmwaao6qn() {
      int x = 285;
      int y = 471;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodki5jb089() {
      int x = 396;
      int y = 10;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcvyyg3ad() {
      int x = 306;
      int y = 284;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodf8szvytz() {
      int x = 170;
      int y = 726;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvlhm6st7() {
      int x = 484;
      int y = 629;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhsgipe34() {
      int x = 263;
      int y = 941;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjbk0re2f() {
      int x = 354;
      int y = 870;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodpng32fkh() {
      int x = 469;
      int y = 885;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodky2ag3kd() {
      int x = 422;
      int y = 852;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvalova1q() {
      int x = 653;
      int y = 523;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodx7e6avx1() {
      int x = 246;
      int y = 770;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod7cwtznu3() {
      int x = 416;
      int y = 834;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6pkp12ol() {
      int x = 664;
      int y = 306;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodd11jcvd5() {
      int x = 470;
      int y = 247;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod42hrszew() {
      int x = 145;
      int y = 241;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodaauscqaw() {
      int x = 954;
      int y = 852;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjxcbor1r() {
      int x = 121;
      int y = 530;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodljqz4wog() {
      int x = 594;
      int y = 166;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4lgtzduf() {
      int x = 634;
      int y = 498;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodibzbdyat() {
      int x = 69;
      int y = 868;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrd0dtt1d() {
      int x = 179;
      int y = 409;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrunnb936() {
      int x = 619;
      int y = 711;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxw1j518i() {
      int x = 924;
      int y = 721;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodt5dotvy5() {
      int x = 628;
      int y = 209;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod533we5ip() {
      int x = 176;
      int y = 187;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod2xfapxbj() {
      int x = 37;
      int y = 514;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodpj42ccma() {
      int x = 939;
      int y = 284;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxmzqlzqx() {
      int x = 782;
      int y = 61;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodn427ixag() {
      int x = 362;
      int y = 920;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodkju3gv8n() {
      int x = 752;
      int y = 375;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodd9t50yh2() {
      int x = 797;
      int y = 778;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodbyywfmam() {
      int x = 539;
      int y = 548;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodebhb6547() {
      int x = 816;
      int y = 493;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3472jn0i() {
      int x = 118;
      int y = 306;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodnd4satel() {
      int x = 691;
      int y = 260;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod2aqwxkok() {
      int x = 133;
      int y = 860;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodf2q2fjoo() {
      int x = 831;
      int y = 147;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodra0yhsj7() {
      int x = 623;
      int y = 873;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvfqgtb28() {
      int x = 776;
      int y = 728;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodifyhixfp() {
      int x = 483;
      int y = 249;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcdll617a() {
      int x = 897;
      int y = 154;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodck82jttq() {
      int x = 765;
      int y = 308;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodzhopq29d() {
      int x = 451;
      int y = 116;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0u2z99a0() {
      int x = 143;
      int y = 105;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfm63svx6() {
      int x = 278;
      int y = 499;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodv0lk54l5() {
      int x = 422;
      int y = 124;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodv9jv6q1x() {
      int x = 651;
      int y = 246;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4e8azum2() {
      int x = 772;
      int y = 187;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodl9irhce3() {
      int x = 961;
      int y = 470;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvqruiemx() {
      int x = 16;
      int y = 63;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvhjcvt69() {
      int x = 886;
      int y = 518;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmnc0ya4i() {
      int x = 877;
      int y = 372;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodsg3suto1() {
      int x = 912;
      int y = 473;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod2igqjas0() {
      int x = 521;
      int y = 827;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmxv06cvi() {
      int x = 33;
      int y = 694;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodf7nqp2bf() {
      int x = 807;
      int y = 745;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodnwycg9a2() {
      int x = 121;
      int y = 80;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvorbv339() {
      int x = 725;
      int y = 14;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodajuyu9xb() {
      int x = 778;
      int y = 937;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwovhg18n() {
      int x = 164;
      int y = 280;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxzet0lwm() {
      int x = 996;
      int y = 955;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodnechf1or() {
      int x = 638;
      int y = 702;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodsq4qlbbu() {
      int x = 9;
      int y = 597;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxpv4hyce() {
      int x = 85;
      int y = 324;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod99s23jq6() {
      int x = 379;
      int y = 159;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrgz24atv() {
      int x = 393;
      int y = 969;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrq8xu64y() {
      int x = 554;
      int y = 343;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodv3pc40jw() {
      int x = 688;
      int y = 111;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodtm10jind() {
      int x = 659;
      int y = 901;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodnjilmdgf() {
      int x = 239;
      int y = 926;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodnjasey2x() {
      int x = 447;
      int y = 80;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwjeldl94() {
      int x = 74;
      int y = 164;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodbn6sf9sx() {
      int x = 874;
      int y = 839;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodeqmlid33() {
      int x = 455;
      int y = 266;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodu4jba0ea() {
      int x = 568;
      int y = 106;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodsec10zyd() {
      int x = 885;
      int y = 607;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodpzer2dp9() {
      int x = 416;
      int y = 2;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrv8fzo6v() {
      int x = 298;
      int y = 177;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvu7xrkjo() {
      int x = 659;
      int y = 237;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod7jbr4qxm() {
      int x = 693;
      int y = 490;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodsgeo7l6f() {
      int x = 558;
      int y = 608;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjz46vggx() {
      int x = 390;
      int y = 866;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0gu05jaa() {
      int x = 683;
      int y = 72;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhtqcznig() {
      int x = 553;
      int y = 704;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmiyjvk00() {
      int x = 14;
      int y = 771;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod5v037r2l() {
      int x = 53;
      int y = 233;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodknnm5gh2() {
      int x = 18;
      int y = 382;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodyl6qmzq6() {
      int x = 170;
      int y = 214;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0u46n2ub() {
      int x = 42;
      int y = 967;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodctnnqwrh() {
      int x = 919;
      int y = 403;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0be2reyp() {
      int x = 561;
      int y = 66;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodp9x63cn0() {
      int x = 333;
      int y = 62;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddb4d60c8() {
      int x = 885;
      int y = 970;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodimhqlol3() {
      int x = 908;
      int y = 649;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodutfq7ngd() {
      int x = 817;
      int y = 341;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxnpuonrs() {
      int x = 460;
      int y = 50;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodeqbczoq6() {
      int x = 48;
      int y = 414;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqs9b945k() {
      int x = 496;
      int y = 284;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodd7nwkolm() {
      int x = 474;
      int y = 116;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1t4kvocl() {
      int x = 714;
      int y = 774;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvhhtljty() {
      int x = 32;
      int y = 213;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrgo2k9r1() {
      int x = 280;
      int y = 874;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0ihs5kdv() {
      int x = 383;
      int y = 922;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod2cn4nc20() {
      int x = 192;
      int y = 867;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1mtfjxrs() {
      int x = 48;
      int y = 377;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqnix4nxy() {
      int x = 581;
      int y = 864;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8o5odp35() {
      int x = 933;
      int y = 631;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodis2psp6h() {
      int x = 616;
      int y = 550;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmntffxiz() {
      int x = 684;
      int y = 123;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod7zh143j6() {
      int x = 157;
      int y = 138;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqnxw46xv() {
      int x = 792;
      int y = 449;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmys3qzd0() {
      int x = 610;
      int y = 338;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodw7txsnyz() {
      int x = 938;
      int y = 822;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodsdlx3jmx() {
      int x = 637;
      int y = 88;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1icgl6ya() {
      int x = 671;
      int y = 345;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqbb3riso() {
      int x = 548;
      int y = 380;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgw7eqyk8() {
      int x = 286;
      int y = 334;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodp4qk7tkp() {
      int x = 146;
      int y = 376;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodpmj0h55n() {
      int x = 639;
      int y = 884;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgw83pdf4() {
      int x = 280;
      int y = 901;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0aq1swas() {
      int x = 182;
      int y = 718;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodsf2wj41b() {
      int x = 167;
      int y = 974;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod5ofofc07() {
      int x = 218;
      int y = 761;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodh6vmxm1c() {
      int x = 246;
      int y = 674;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodbuf29hz0() {
      int x = 219;
      int y = 426;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6qtv8w47() {
      int x = 21;
      int y = 189;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3zhfd81x() {
      int x = 884;
      int y = 230;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod21hpu10j() {
      int x = 266;
      int y = 72;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodomlmrj0r() {
      int x = 777;
      int y = 191;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddpqgtobd() {
      int x = 668;
      int y = 607;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodf10kw0hu() {
      int x = 447;
      int y = 768;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod33yhrzsx() {
      int x = 551;
      int y = 958;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcpzkvq4b() {
      int x = 318;
      int y = 682;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1nntsth2() {
      int x = 561;
      int y = 631;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodchfz22h4() {
      int x = 77;
      int y = 467;
      return x > y ? x + y : x - y;
   }

   public static int obfMethode8xak2nr() {
      int x = 691;
      int y = 494;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgfv6w76s() {
      int x = 188;
      int y = 706;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodl5zc0vfh() {
      int x = 243;
      int y = 912;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodebm5mn1p() {
      int x = 729;
      int y = 911;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjjflebz0() {
      int x = 338;
      int y = 221;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodnyvx24u3() {
      int x = 466;
      int y = 491;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrmhsn4cc() {
      int x = 19;
      int y = 149;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodts0gs2hz() {
      int x = 844;
      int y = 239;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodpm1ugbxd() {
      int x = 765;
      int y = 99;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodef1ugjow() {
      int x = 403;
      int y = 861;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3yv6rfvh() {
      int x = 71;
      int y = 312;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvqqm4dhw() {
      int x = 353;
      int y = 847;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodzojr5rwp() {
      int x = 232;
      int y = 352;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodizg76fjh() {
      int x = 29;
      int y = 213;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfzwzhf4p() {
      int x = 969;
      int y = 550;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodscngnw1o() {
      int x = 337;
      int y = 302;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodc9lzz49l() {
      int x = 546;
      int y = 437;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod67ad5ktr() {
      int x = 881;
      int y = 110;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoduefg6raw() {
      int x = 955;
      int y = 446;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodr5ntbxwz() {
      int x = 113;
      int y = 724;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodt4db464j() {
      int x = 347;
      int y = 372;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodyfvhqzrr() {
      int x = 287;
      int y = 426;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodljbjgf4b() {
      int x = 613;
      int y = 589;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodk7kd7g9u() {
      int x = 967;
      int y = 369;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodimy5zbal() {
      int x = 623;
      int y = 492;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodocd0v28i() {
      int x = 52;
      int y = 690;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodyc0ps6uf() {
      int x = 677;
      int y = 131;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvz62s792() {
      int x = 478;
      int y = 747;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodp9amu2t0() {
      int x = 456;
      int y = 349;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvfv3o08a() {
      int x = 677;
      int y = 524;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod84s3zb21() {
      int x = 856;
      int y = 963;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvb4y5pr0() {
      int x = 771;
      int y = 996;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6hwebba3() {
      int x = 160;
      int y = 471;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrjfrbrjv() {
      int x = 360;
      int y = 192;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8x6sr6tf() {
      int x = 448;
      int y = 914;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodnu25aehq() {
      int x = 234;
      int y = 353;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodyri1vfb4() {
      int x = 864;
      int y = 48;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmn925wup() {
      int x = 469;
      int y = 246;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodg9rx33aw() {
      int x = 213;
      int y = 466;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod7d45f2aa() {
      int x = 387;
      int y = 770;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodn1nk4tlf() {
      int x = 854;
      int y = 171;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodw5mbccdw() {
      int x = 253;
      int y = 80;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodkhhydl3i() {
      int x = 214;
      int y = 841;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6kzskzyx() {
      int x = 484;
      int y = 761;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhrqkh1x6() {
      int x = 858;
      int y = 603;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodektns333() {
      int x = 803;
      int y = 866;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodkrx95x1f() {
      int x = 379;
      int y = 703;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqcvm36mh() {
      int x = 223;
      int y = 861;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod47888yjh() {
      int x = 605;
      int y = 479;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodz96pts1i() {
      int x = 389;
      int y = 935;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodoueptvqu() {
      int x = 405;
      int y = 316;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqzoh8m05() {
      int x = 89;
      int y = 605;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodbkyg1vs4() {
      int x = 986;
      int y = 281;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodu3xkai27() {
      int x = 107;
      int y = 489;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodyxylpyuk() {
      int x = 856;
      int y = 748;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodt3qp1ojp() {
      int x = 518;
      int y = 246;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhcixjjb8() {
      int x = 627;
      int y = 839;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodzk58xmsn() {
      int x = 375;
      int y = 959;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodzkpairy6() {
      int x = 289;
      int y = 333;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgt47ljsp() {
      int x = 219;
      int y = 332;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4xq1g03p() {
      int x = 84;
      int y = 829;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodx19601e2() {
      int x = 227;
      int y = 165;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmnqawxwq() {
      int x = 287;
      int y = 690;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodg9uro30n() {
      int x = 61;
      int y = 156;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodumbqhn03() {
      int x = 764;
      int y = 60;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodl4my45z5() {
      int x = 633;
      int y = 835;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3rhtcb7k() {
      int x = 479;
      int y = 602;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod2w04tdo4() {
      int x = 245;
      int y = 903;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgenc3oyc() {
      int x = 645;
      int y = 816;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodkpnaii2l() {
      int x = 190;
      int y = 545;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodva21v9sg() {
      int x = 144;
      int y = 883;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodr85ix8x3() {
      int x = 847;
      int y = 142;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod7jn6fcy4() {
      int x = 277;
      int y = 923;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodbkmnskr2() {
      int x = 984;
      int y = 104;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodl23iton2() {
      int x = 751;
      int y = 344;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodsdvpdixw() {
      int x = 140;
      int y = 124;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodp57g9uw1() {
      int x = 607;
      int y = 850;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod29urwsvk() {
      int x = 963;
      int y = 242;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodo2mw9ijn() {
      int x = 848;
      int y = 876;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodbosdczqs() {
      int x = 942;
      int y = 405;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxvz8r9ux() {
      int x = 256;
      int y = 44;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrd3nggq2() {
      int x = 526;
      int y = 895;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodha14nsb0() {
      int x = 559;
      int y = 61;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodtlt4zksz() {
      int x = 193;
      int y = 636;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6ww2c6nr() {
      int x = 157;
      int y = 207;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwpmk5uj9() {
      int x = 909;
      int y = 66;
      return x > y ? x + y : x - y;
   }

   public static int obfMethods62exf9d() {
      int x = 983;
      int y = 114;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3vqdnd7j() {
      int x = 996;
      int y = 980;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwrtnkemt() {
      int x = 774;
      int y = 350;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodoifiww40() {
      int x = 139;
      int y = 573;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4ka61sr8() {
      int x = 275;
      int y = 675;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4isdws7m() {
      int x = 750;
      int y = 561;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmdq0idn4() {
      int x = 834;
      int y = 124;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodflykyo1g() {
      int x = 464;
      int y = 341;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjmfgqojw() {
      int x = 556;
      int y = 576;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodzh8tymp5() {
      int x = 284;
      int y = 215;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodtkjrm8a3() {
      int x = 112;
      int y = 641;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4el351rh() {
      int x = 432;
      int y = 263;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0cyte33u() {
      int x = 28;
      int y = 919;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod7fvnqi9w() {
      int x = 123;
      int y = 749;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodj7887xjn() {
      int x = 679;
      int y = 879;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodlda21qzc() {
      int x = 288;
      int y = 464;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod110g59e0() {
      int x = 851;
      int y = 638;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjk204k9q() {
      int x = 105;
      int y = 919;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgotrr1pb() {
      int x = 262;
      int y = 29;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxbw1g1sz() {
      int x = 417;
      int y = 43;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjkdhdykn() {
      int x = 29;
      int y = 552;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodzi8bbhks() {
      int x = 902;
      int y = 363;
      return x > y ? x + y : x - y;
   }

   public static int obfMethododjr5mdq() {
      int x = 18;
      int y = 787;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8i4ag98t() {
      int x = 180;
      int y = 396;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrzki3ot7() {
      int x = 193;
      int y = 622;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod37eou7df() {
      int x = 365;
      int y = 555;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod34lfxsgp() {
      int x = 727;
      int y = 249;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod30xdxnzk() {
      int x = 947;
      int y = 385;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodpxg6vqkw() {
      int x = 91;
      int y = 993;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxwq8zrdz() {
      int x = 962;
      int y = 960;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodpetpywpy() {
      int x = 249;
      int y = 890;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1t6y28yr() {
      int x = 938;
      int y = 562;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodptl6rvuf() {
      int x = 113;
      int y = 639;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjnfsboh8() {
      int x = 833;
      int y = 755;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod7jnp6itr() {
      int x = 175;
      int y = 174;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmlon40jn() {
      int x = 243;
      int y = 501;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod398spmid() {
      int x = 23;
      int y = 685;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodplxq1nal() {
      int x = 309;
      int y = 277;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodlbiu185t() {
      int x = 887;
      int y = 70;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodn88z19ca() {
      int x = 674;
      int y = 183;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8cf8ok1h() {
      int x = 18;
      int y = 749;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfui0vjd9() {
      int x = 732;
      int y = 322;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodbu6b3lyz() {
      int x = 166;
      int y = 67;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfy4k2pbj() {
      int x = 317;
      int y = 257;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8h3qtb4e() {
      int x = 896;
      int y = 415;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodsqdv1jbb() {
      int x = 112;
      int y = 247;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodib3yd628() {
      int x = 834;
      int y = 960;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod9j9wgaow() {
      int x = 771;
      int y = 719;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3wzek5of() {
      int x = 444;
      int y = 255;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoda8ijk9p0() {
      int x = 675;
      int y = 227;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod25gcxr3w() {
      int x = 274;
      int y = 514;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1rqex2hg() {
      int x = 8;
      int y = 31;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodavz8f8i5() {
      int x = 655;
      int y = 430;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4h8dugh7() {
      int x = 589;
      int y = 977;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodu63ex5uo() {
      int x = 16;
      int y = 573;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodc2ck3qp4() {
      int x = 297;
      int y = 687;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodbvjnhzbg() {
      int x = 66;
      int y = 177;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddwh1momo() {
      int x = 88;
      int y = 420;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodk82z1qzo() {
      int x = 722;
      int y = 604;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddou08op3() {
      int x = 115;
      int y = 413;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxjysn18l() {
      int x = 899;
      int y = 231;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod2d30bveq() {
      int x = 112;
      int y = 174;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodpabvcvnf() {
      int x = 317;
      int y = 323;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3yscjhh7() {
      int x = 626;
      int y = 681;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodc68r9ffv() {
      int x = 127;
      int y = 788;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodm55sbmtn() {
      int x = 724;
      int y = 797;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodx5ocydw0() {
      int x = 962;
      int y = 33;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcyxf1rks() {
      int x = 705;
      int y = 17;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodi0ja7yqe() {
      int x = 973;
      int y = 337;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodzy0g5osj() {
      int x = 416;
      int y = 456;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6j04y6dk() {
      int x = 569;
      int y = 709;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0111j5zm() {
      int x = 631;
      int y = 285;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodaro5ebeh() {
      int x = 46;
      int y = 937;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodseit2zi7() {
      int x = 483;
      int y = 46;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodehjb5uzg() {
      int x = 883;
      int y = 412;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8s8z7n6k() {
      int x = 66;
      int y = 980;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodj0c6svwf() {
      int x = 825;
      int y = 618;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8gz4hadl() {
      int x = 132;
      int y = 522;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodbwdqrkk3() {
      int x = 194;
      int y = 391;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodul41mx9w() {
      int x = 772;
      int y = 398;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3yc1lr0f() {
      int x = 317;
      int y = 877;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhz6mro8m() {
      int x = 725;
      int y = 255;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqz1a1o3d() {
      int x = 96;
      int y = 83;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6x5lufve() {
      int x = 479;
      int y = 512;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrqwm6cui() {
      int x = 930;
      int y = 512;
      return x > y ? x + y : x - y;
   }

   public static int obfMethods2f137nz() {
      int x = 775;
      int y = 386;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxu4gmrzd() {
      int x = 589;
      int y = 817;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodh8f2qc4k() {
      int x = 959;
      int y = 516;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod33389enf() {
      int x = 329;
      int y = 248;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodbdv7cyty() {
      int x = 30;
      int y = 943;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodr9icy018() {
      int x = 13;
      int y = 63;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1w7xqrgg() {
      int x = 482;
      int y = 839;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6m82pymi() {
      int x = 227;
      int y = 205;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhc1m9y8z() {
      int x = 938;
      int y = 198;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodsd8gz6zw() {
      int x = 884;
      int y = 159;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjgzgwfdf() {
      int x = 961;
      int y = 864;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvpkb0ioj() {
      int x = 99;
      int y = 24;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodd8071icq() {
      int x = 59;
      int y = 713;
      return x > y ? x + y : x - y;
   }

   public static int obfMethody9ptk1f1() {
      int x = 887;
      int y = 302;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxyka4oqb() {
      int x = 70;
      int y = 894;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfi2uhbmi() {
      int x = 698;
      int y = 861;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoda242qrtl() {
      int x = 953;
      int y = 877;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddybmr4dx() {
      int x = 362;
      int y = 970;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrldzxu4w() {
      int x = 341;
      int y = 721;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvsn9km7k() {
      int x = 581;
      int y = 305;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodyqqu33f3() {
      int x = 538;
      int y = 84;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod7gjpvjj9() {
      int x = 16;
      int y = 796;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod45vr1u22() {
      int x = 151;
      int y = 466;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgwf8zddq() {
      int x = 249;
      int y = 423;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3zroevvr() {
      int x = 895;
      int y = 691;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6p2qhe8l() {
      int x = 821;
      int y = 592;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhmaklxz5() {
      int x = 762;
      int y = 709;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmc1v34g0() {
      int x = 459;
      int y = 782;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvhw3puzi() {
      int x = 375;
      int y = 864;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodsga4ppt8() {
      int x = 778;
      int y = 529;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod49qe6umr() {
      int x = 189;
      int y = 436;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod09wc54tt() {
      int x = 259;
      int y = 130;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgxosmcd5() {
      int x = 741;
      int y = 689;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4xhyow8a() {
      int x = 441;
      int y = 313;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4c0z6z75() {
      int x = 59;
      int y = 20;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjp9bncz8() {
      int x = 217;
      int y = 503;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4tmxq62w() {
      int x = 89;
      int y = 975;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwgz0bsyf() {
      int x = 311;
      int y = 24;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcabfz0bj() {
      int x = 505;
      int y = 585;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqbt4ryye() {
      int x = 182;
      int y = 563;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmp0q343q() {
      int x = 399;
      int y = 47;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1qnbnjv7() {
      int x = 196;
      int y = 561;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod07eodis5() {
      int x = 928;
      int y = 334;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod7b83o80w() {
      int x = 567;
      int y = 32;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodzhwl124i() {
      int x = 207;
      int y = 748;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfvtmug91() {
      int x = 436;
      int y = 21;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodzw8o0sdj() {
      int x = 189;
      int y = 146;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6qrximx6() {
      int x = 384;
      int y = 238;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhcwvoki3() {
      int x = 884;
      int y = 381;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodx1bfxwl5() {
      int x = 560;
      int y = 919;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodeea3schp() {
      int x = 691;
      int y = 787;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodzk2503gj() {
      int x = 859;
      int y = 815;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoduzrlbd6d() {
      int x = 54;
      int y = 208;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgwtb66ki() {
      int x = 683;
      int y = 126;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodksvpa5ze() {
      int x = 222;
      int y = 972;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodq1o9bhck() {
      int x = 578;
      int y = 21;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodv87jjub3() {
      int x = 34;
      int y = 452;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmcew0hqk() {
      int x = 527;
      int y = 956;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod9bxu3ank() {
      int x = 960;
      int y = 413;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod9sj2o7yk() {
      int x = 42;
      int y = 453;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodsh1a9j9l() {
      int x = 18;
      int y = 24;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod81onvy8u() {
      int x = 543;
      int y = 652;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodarvk1n62() {
      int x = 30;
      int y = 300;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodztjtpq96() {
      int x = 496;
      int y = 177;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodlrnygnwq() {
      int x = 405;
      int y = 115;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodlhxsgqso() {
      int x = 503;
      int y = 413;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodw58kktok() {
      int x = 804;
      int y = 842;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmef42jka() {
      int x = 47;
      int y = 989;
      return x > y ? x + y : x - y;
   }

   public static int obfMethode6bn9rp3() {
      int x = 62;
      int y = 320;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodesycvixq() {
      int x = 560;
      int y = 573;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddh3zyab2() {
      int x = 692;
      int y = 346;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodx5di6ww1() {
      int x = 931;
      int y = 311;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6nymvcui() {
      int x = 156;
      int y = 980;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodx0eck6xw() {
      int x = 338;
      int y = 521;
      return x > y ? x + y : x - y;
   }

   public static int obfMethods2mmohxi() {
      int x = 748;
      int y = 646;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodj32kfne5() {
      int x = 231;
      int y = 694;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjm1yglqj() {
      int x = 42;
      int y = 704;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvhcr45d4() {
      int x = 239;
      int y = 963;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodns7qmpqt() {
      int x = 198;
      int y = 563;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddnug3irr() {
      int x = 439;
      int y = 560;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvr40xyaf() {
      int x = 565;
      int y = 615;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgsb717yw() {
      int x = 508;
      int y = 19;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodg72j2ywg() {
      int x = 836;
      int y = 595;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodkpogycg7() {
      int x = 740;
      int y = 895;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodu1rgjxep() {
      int x = 301;
      int y = 546;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfrpmzf8b() {
      int x = 846;
      int y = 673;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6drzcbaj() {
      int x = 311;
      int y = 401;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqwo3ukqx() {
      int x = 236;
      int y = 858;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodml44eptu() {
      int x = 760;
      int y = 74;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodi4fc4sjf() {
      int x = 405;
      int y = 416;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfh4wnqhb() {
      int x = 789;
      int y = 530;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrxv8m449() {
      int x = 96;
      int y = 554;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodz6izlqtp() {
      int x = 354;
      int y = 155;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodpge1gx0v() {
      int x = 846;
      int y = 422;
      return x > y ? x + y : x - y;
   }

   public static int obfMethods4wmhow5() {
      int x = 286;
      int y = 886;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrp1u3rst() {
      int x = 437;
      int y = 598;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodut4cvfbe() {
      int x = 545;
      int y = 62;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjf8bp72s() {
      int x = 389;
      int y = 654;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodt66nvn5i() {
      int x = 657;
      int y = 785;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod7i7m1hqh() {
      int x = 615;
      int y = 862;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0h4gvrtg() {
      int x = 555;
      int y = 625;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodbpzujh77() {
      int x = 283;
      int y = 673;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxc0z4ddz() {
      int x = 873;
      int y = 855;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwlmfhufu() {
      int x = 502;
      int y = 19;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwkd6yjbq() {
      int x = 57;
      int y = 718;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodj4leryy8() {
      int x = 221;
      int y = 0;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodtk93mqun() {
      int x = 898;
      int y = 203;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod94j44ykf() {
      int x = 86;
      int y = 178;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodi30tkbw6() {
      int x = 264;
      int y = 553;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodug7nzead() {
      int x = 611;
      int y = 150;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1unj67ro() {
      int x = 442;
      int y = 729;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodpkhesn98() {
      int x = 567;
      int y = 852;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodts05wd0v() {
      int x = 535;
      int y = 617;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod22br9jrj() {
      int x = 856;
      int y = 959;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod3lkl1ic8() {
      int x = 404;
      int y = 268;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod2d9i9ujo() {
      int x = 378;
      int y = 844;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodzopbxwn3() {
      int x = 614;
      int y = 921;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod260w59aq() {
      int x = 26;
      int y = 721;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgjdofybg() {
      int x = 383;
      int y = 524;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4i9pqx9q() {
      int x = 365;
      int y = 421;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodyxuilc6i() {
      int x = 303;
      int y = 497;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqsz18kvc() {
      int x = 311;
      int y = 529;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodl9p44722() {
      int x = 245;
      int y = 773;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodj6ytw7qw() {
      int x = 227;
      int y = 247;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod2dejuroc() {
      int x = 130;
      int y = 612;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodefvh33mo() {
      int x = 660;
      int y = 58;
      return x > y ? x + y : x - y;
   }

   public static int obfMethody2xkb2r4() {
      int x = 150;
      int y = 722;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8mwjzhgg() {
      int x = 741;
      int y = 93;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod26jeqd3i() {
      int x = 727;
      int y = 82;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodlnmygkaf() {
      int x = 157;
      int y = 610;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6io8ck2v() {
      int x = 739;
      int y = 285;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodt1vxuk9j() {
      int x = 6;
      int y = 541;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod8qladzqh() {
      int x = 227;
      int y = 737;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodeimg3yie() {
      int x = 769;
      int y = 941;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxkiiag6p() {
      int x = 639;
      int y = 883;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodg7yznbuc() {
      int x = 378;
      int y = 152;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4erujwqf() {
      int x = 664;
      int y = 393;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodizn4ygz6() {
      int x = 999;
      int y = 948;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjl6mhqbw() {
      int x = 933;
      int y = 936;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodi3pjx89i() {
      int x = 812;
      int y = 955;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxea066j8() {
      int x = 835;
      int y = 166;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0l2dmgms() {
      int x = 357;
      int y = 99;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod7urwmr68() {
      int x = 281;
      int y = 828;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodlwvwxzrv() {
      int x = 410;
      int y = 723;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1sbje3aj() {
      int x = 562;
      int y = 251;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodqcovmbec() {
      int x = 650;
      int y = 474;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodddy96l6b() {
      int x = 265;
      int y = 81;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodr9jcuxpz() {
      int x = 365;
      int y = 864;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvj1fsnax() {
      int x = 71;
      int y = 345;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodfc6f5yzc() {
      int x = 561;
      int y = 39;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvhmq4qm9() {
      int x = 731;
      int y = 564;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodaanua96b() {
      int x = 969;
      int y = 802;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodit43hsqu() {
      int x = 357;
      int y = 388;
      return x > y ? x + y : x - y;
   }

   public static int obfMethods2ec4l8v() {
      int x = 450;
      int y = 632;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodsh97nx79() {
      int x = 6;
      int y = 59;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodr88qlzau() {
      int x = 179;
      int y = 365;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodyifq7k41() {
      int x = 835;
      int y = 40;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodnl3rgcat() {
      int x = 722;
      int y = 486;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodhji5tyvy() {
      int x = 818;
      int y = 140;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod426zokqo() {
      int x = 963;
      int y = 50;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrtgfwnxx() {
      int x = 407;
      int y = 452;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod2597jjwr() {
      int x = 589;
      int y = 954;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvfnhkdhg() {
      int x = 537;
      int y = 543;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod30wwf5rh() {
      int x = 193;
      int y = 488;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod67xklqkg() {
      int x = 206;
      int y = 111;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodn2zvln3x() {
      int x = 153;
      int y = 996;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcy7sl2ch() {
      int x = 354;
      int y = 254;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodr0nfq156() {
      int x = 559;
      int y = 918;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxwiu6uog() {
      int x = 58;
      int y = 503;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodrdvuct3j() {
      int x = 57;
      int y = 92;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod2fxdxkca() {
      int x = 293;
      int y = 553;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod7jukk5mi() {
      int x = 635;
      int y = 315;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcog44tgd() {
      int x = 581;
      int y = 251;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodvigpipdn() {
      int x = 599;
      int y = 573;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodorzsster() {
      int x = 370;
      int y = 397;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodc4jkld6b() {
      int x = 167;
      int y = 218;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodahp6yopk() {
      int x = 0;
      int y = 577;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodujjupcfe() {
      int x = 290;
      int y = 861;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod5u2g0fhu() {
      int x = 190;
      int y = 210;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4xwjvle1() {
      int x = 753;
      int y = 555;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodxhxqa0c5() {
      int x = 402;
      int y = 586;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodcakdubyl() {
      int x = 390;
      int y = 126;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodjinyv3ii() {
      int x = 414;
      int y = 416;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1c08dokm() {
      int x = 886;
      int y = 179;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgkbh02vj() {
      int x = 808;
      int y = 768;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodofpn13ax() {
      int x = 873;
      int y = 414;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodnoc5pjr1() {
      int x = 697;
      int y = 243;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod1v8nsdwf() {
      int x = 308;
      int y = 829;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodgd2q96z6() {
      int x = 956;
      int y = 151;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod4ju49v6n() {
      int x = 702;
      int y = 898;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodwe953190() {
      int x = 799;
      int y = 154;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodaxpk86te() {
      int x = 198;
      int y = 641;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod9u9n7i6g() {
      int x = 538;
      int y = 112;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod6h6vt3qs() {
      int x = 182;
      int y = 829;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodmqgrg1ky() {
      int x = 662;
      int y = 545;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodka4nznlb() {
      int x = 366;
      int y = 394;
      return x > y ? x + y : x - y;
   }

   public static int obfMethoddrwyd2hx() {
      int x = 510;
      int y = 616;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodblp5tmn3() {
      int x = 453;
      int y = 926;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodz5g27w08() {
      int x = 273;
      int y = 184;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodofrdxat5() {
      int x = 834;
      int y = 24;
      return x > y ? x + y : x - y;
   }

   public static int obfMethod0t09ro78() {
      int x = 757;
      int y = 208;
      return x > y ? x + y : x - y;
   }

   public static int obfMethodo6cohr03() {
      int x = 776;
      int y = 946;
      return x > y ? x + y : x - y;
   }

   static {
      a = LOGGER;
   }
}
