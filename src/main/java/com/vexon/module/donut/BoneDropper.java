package com.vexon.module.donut;

import com.vexon.module.Category;
import com.vexon.module.Module;
import com.vexon.module.setting.ModeSetting;
import com.vexon.module.setting.Setting;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.minecraft.class_1268;
import net.minecraft.class_1703;
import net.minecraft.class_1713;
import net.minecraft.class_1735;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_239;
import net.minecraft.class_3965;
import net.minecraft.class_437;
import net.minecraft.class_465;
import net.minecraft.class_634;
import net.minecraft.class_239.class_240;

public final class BoneDropper extends Module {
   private final ModeSetting mode = new ModeSetting("Mode", "Spawner", new String[]{"Spawner", "Orders"});
   private final Setting<Integer> delay = new Setting<Integer>("Delay", 300, 100, 2000);
   private State state;
   private String activeMode;
   private long nextActionTime;
   private int boneCountBeforeDrop;
   private long dropStartedAt;
   private boolean gridWasReady;

   public BoneDropper() {
      super("BoneDropper", Category.VISUALS);
      this.state = BoneDropper.State.SPAWNER_OPEN_MENU;
      this.addSetting(this.mode);
      this.addSetting(this.delay);
      this.activeMode = (String)this.mode.getValue();
   }

   public void onEnable() {
      this.resetModeState();
   }

   public void onDisable() {
      this.state = BoneDropper.State.SPAWNER_OPEN_MENU;
      this.nextActionTime = 0L;
   }

   public void onTick() {
      if (mc.field_1724 != null && mc.field_1687 != null && mc.field_1761 != null) {
         if (mc.field_1755 == null || mc.field_1755 instanceof class_465) {
            if (!((String)this.mode.getValue()).equalsIgnoreCase(this.activeMode)) {
               this.resetModeState();
            }

            if (System.currentTimeMillis() >= this.nextActionTime) {
               if (this.mode.is("Spawner")) {
                  this.runSpawnerMode();
               } else {
                  this.runOrdersMode();
               }
            }
         }
      }
   }

   private void runSpawnerMode() {
      switch (this.state.ordinal()) {
         case 0:
            if (hasOpenScreen()) {
               this.state = BoneDropper.State.SPAWNER_WAIT_MENU;
               this.scheduleDelay();
               return;
            }

            class_239 crosshairTarget = mc.field_1765;
            if (crosshairTarget instanceof class_3965 blockHit) {
               if (crosshairTarget.method_17783() == class_240.field_1332) {
                  mc.field_1761.method_2896(mc.field_1724, class_1268.field_5808, blockHit);
                  mc.field_1724.method_6104(class_1268.field_5808);
               }
            }

            this.state = BoneDropper.State.SPAWNER_WAIT_MENU;
            this.scheduleDelay();
            return;
         case 1:
            if (hasOpenScreen()) {
               this.state = BoneDropper.State.SPAWNER_SCAN_GRID;
               this.scheduleDelay();
               return;
            }
            break;
         case 2:
            class_1703 handler = getOpenHandler();
            if (handler != null) {
               if (!isGridReady(handler)) {
                  this.scheduleDelay();
                  return;
               }

               this.state = BoneDropper.State.SPAWNER_CLICK_DROPPER;
               this.scheduleDelay();
               return;
            }
            break;
         case 3:
            class_1703 handler = getOpenHandler();
            if (handler != null) {
               List<class_1735> slots = getContainerSlots(handler);
               if (slots.isEmpty()) {
                  this.scheduleDelay();
                  return;
               }

               int maxRow = slots.stream().mapToInt((slot) -> slot.field_7872).max().orElse(Integer.MIN_VALUE);
               class_1735 dropperSlot = findSlot(slots, BoneDropper.SlotType.DROPPER, true, maxRow);
               if (dropperSlot == null) {
                  dropperSlot = findSlot(slots, BoneDropper.SlotType.DROPPER, true, Integer.MIN_VALUE);
               }

               if (dropperSlot == null) {
                  for(int slotIndex = slots.size() - 1; slotIndex >= 0; --slotIndex) {
                     class_1735 candidate = (class_1735)slots.get(slotIndex);
                     if (candidate.method_7682()) {
                        dropperSlot = candidate;
                        break;
                     }
                  }
               }

               if (dropperSlot == null) {
                  this.scheduleDelay();
                  return;
               }

               this.gridWasReady = isGridReady(handler);
               if (!this.gridWasReady) {
                  this.state = BoneDropper.State.SPAWNER_SCAN_GRID;
                  this.scheduleDelay();
                  return;
               }

               this.boneCountBeforeDrop = countItem(class_1802.field_8606);
               this.dropStartedAt = System.currentTimeMillis();
               clickSlot(dropperSlot);
               this.state = BoneDropper.State.SPAWNER_WAIT_DROP_CONFIRM;
               this.scheduleDelay();
               return;
            }
            break;
         case 4:
            long now = System.currentTimeMillis();
            class_1703 handler = getOpenHandler();
            boolean gridEmpty = this.gridWasReady && handler != null && !isGridReady(handler);
            boolean boneIncreased = countItem(class_1802.field_8606) > this.boneCountBeforeDrop;
            if (!gridEmpty && !boneIncreased) {
               if (this.dropStartedAt > 0L && now - this.dropStartedAt > 4000L) {
                  this.state = handler == null ? BoneDropper.State.SPAWNER_OPEN_MENU : BoneDropper.State.SPAWNER_SCAN_GRID;
                  this.scheduleDelay();
                  return;
               }

               this.scheduleDelay();
               return;
            }

            if (handler != null && mc.field_1724 != null && mc.field_1755 instanceof class_465) {
               mc.field_1724.method_7346();
               mc.method_1507((class_437)null);
            }

            this.state = BoneDropper.State.SPAWNER_DONE;
            this.nextActionTime = Long.MAX_VALUE;
            return;
         case 5:
            return;
      }

      this.state = BoneDropper.State.SPAWNER_OPEN_MENU;
      this.scheduleDelay();
   }

   private void runOrdersMode() {
      switch (this.state.ordinal()) {
         case 6:
            if (!hasOpenScreen()) {
               sendCommand("/order");
               this.state = BoneDropper.State.ORDERS_WAIT_MENU;
               this.scheduleDelay();
               return;
            }

            this.state = BoneDropper.State.ORDERS_CLICK_CHEST_ONE;
            this.scheduleDelay();
            return;
         case 7:
            if (!hasOpenScreen()) {
               sendCommand("/order");
               this.scheduleDelay();
               return;
            }

            this.state = BoneDropper.State.ORDERS_CLICK_CHEST_ONE;
            this.scheduleDelay();
            return;
         case 8:
            this.clickMatchingSlot(BoneDropper.SlotType.CHEST, BoneDropper.State.ORDERS_CLICK_BONE);
            return;
         case 9:
            this.clickMatchingSlot(BoneDropper.SlotType.BONE, BoneDropper.State.ORDERS_CLICK_CHEST_TWO);
            return;
         case 10:
            this.clickMatchingSlot(BoneDropper.SlotType.CHEST, BoneDropper.State.ORDERS_CLICK_DROPPER_ONE);
            return;
         case 11:
            this.clickMatchingSlot(BoneDropper.SlotType.DROPPER, BoneDropper.State.ORDERS_CLICK_ARROW);
            return;
         case 12:
            this.clickMatchingSlot(BoneDropper.SlotType.ARROW, BoneDropper.State.ORDERS_CLICK_DROPPER_TWO);
            return;
         case 13:
            this.clickMatchingSlot(BoneDropper.SlotType.DROPPER, BoneDropper.State.ORDERS_CLICK_CHEST_ONE);
            return;
         default:
            this.state = BoneDropper.State.ORDERS_SEND_COMMAND;
            this.scheduleDelay();
      }
   }

   private void clickMatchingSlot(SlotType slotType, State nextState) {
      class_1703 handler = getOpenHandler();
      if (handler == null) {
         sendCommand("/order");
         this.scheduleDelay();
      } else {
         class_1735 slot = findSlot(handler, slotType, slotType == BoneDropper.SlotType.DROPPER || slotType == BoneDropper.SlotType.ARROW);
         if (slot == null) {
            this.scheduleDelay();
         } else {
            clickSlot(slot);
            this.state = nextState;
            this.scheduleDelay();
         }
      }
   }

   private static boolean isGridReady(class_1703 handler) {
      List<class_1735> gridSlots = getGridSlots(handler);
      if (gridSlots.isEmpty()) {
         return false;
      } else {
         for(class_1735 slot : gridSlots) {
            if (slot.method_7682()) {
               class_1799 stack = slot.method_7677();
               if (!stack.method_7960() && !matchesSlotType(stack, BoneDropper.SlotType.BONE)) {
                  return false;
               }
            }
         }

         return true;
      }
   }

   private static List<class_1735> getGridSlots(class_1703 handler) {
      List<class_1735> containerSlots = getContainerSlots(handler);
      if (containerSlots.isEmpty()) {
         return List.of();
      } else {
         int maxRow = containerSlots.stream().mapToInt((slotx) -> slotx.field_7872).max().orElse(Integer.MIN_VALUE);
         ArrayList<class_1735> gridSlots = new ArrayList();

         for(class_1735 slot : containerSlots) {
            if (slot.field_7872 < maxRow) {
               gridSlots.add(slot);
            }
         }

         if (gridSlots.isEmpty()) {
            return containerSlots;
         } else {
            return gridSlots;
         }
      }
   }

   private static class_1735 findSlot(class_1703 handler, SlotType slotType, boolean preferHighest) {
      return findSlot(getContainerSlots(handler), slotType, preferHighest, Integer.MIN_VALUE);
   }

   private static class_1735 findSlot(List<class_1735> slots, SlotType slotType, boolean preferHighest, int rowFilter) {
      class_1735 best = null;

      for(class_1735 slot : slots) {
         if (slot.method_7682() && (rowFilter == Integer.MIN_VALUE || slot.field_7872 == rowFilter) && matchesSlotType(slot.method_7677(), slotType)) {
            if (best == null) {
               best = slot;
            } else if (preferHighest) {
               if (slot.field_7872 > best.field_7872 || slot.field_7872 == best.field_7872 && slot.field_7873 > best.field_7873) {
                  best = slot;
               }
            } else if (slot.field_7872 < best.field_7872 || slot.field_7872 == best.field_7872 && slot.field_7873 < best.field_7873) {
               best = slot;
            }
         }
      }

      return best;
   }

   private static boolean matchesSlotType(class_1799 stack, SlotType slotType) {
      if (stack != null && !stack.method_7960()) {
         class_1792 item = stack.method_7909();
         String name = stack.method_7964().getString().toLowerCase(Locale.ROOT);
         boolean var10000;
         switch (slotType.ordinal()) {
            case 0 -> var10000 = item == class_1802.field_8606 || name.contains("bone");
            case 1 -> var10000 = item == class_1802.field_8106 || item == class_1802.field_8247 || item == class_1802.field_8466 || name.contains("chest") || name.contains("truhe");
            case 2 -> var10000 = item == class_1802.field_8878 || name.contains("dropper");
            case 3 -> var10000 = item == class_1802.field_8107 || name.contains("arrow") || name.contains("pfeil");
            default -> throw new MatchException((String)null, (Throwable)null);
         }

         return var10000;
      } else {
         return false;
      }
   }

   private static List<class_1735> getContainerSlots(class_1703 handler) {
      if (handler != null && handler.field_7761 != null && !handler.field_7761.isEmpty()) {
         int containerSize = Math.max(0, handler.field_7761.size() - 36);
         if (containerSize == 0) {
            containerSize = handler.field_7761.size();
         }

         ArrayList<class_1735> slots = new ArrayList(containerSize);

         for(int index = 0; index < containerSize; ++index) {
            slots.add((class_1735)handler.field_7761.get(index));
         }

         return slots;
      } else {
         return List.of();
      }
   }

   private static int countItem(class_1792 item) {
      if (mc.field_1724 == null) {
         return 0;
      } else {
         int count = 0;

         for(int index = 0; index < mc.field_1724.method_31548().method_5439(); ++index) {
            class_1799 stack = mc.field_1724.method_31548().method_5438(index);
            if (!stack.method_7960() && stack.method_31574(item)) {
               count += stack.method_7947();
            }
         }

         return count;
      }
   }

   private static void clickSlot(class_1735 slot) {
      if (slot != null && mc.field_1724 != null && mc.field_1761 != null) {
         mc.field_1761.method_2906(mc.field_1724.field_7512.field_7763, slot.field_7874, 0, class_1713.field_7790, mc.field_1724);
      }
   }

   private static class_1703 getOpenHandler() {
      return mc.field_1755 instanceof class_465 && mc.field_1724 != null ? mc.field_1724.field_7512 : null;
   }

   private static boolean hasOpenScreen() {
      return getOpenHandler() != null;
   }

   private static void sendCommand(String command) {
      class_634 networkHandler = mc.field_1724 != null ? mc.field_1724.field_3944 : mc.method_1562();
      if (networkHandler != null) {
         String payload = command.startsWith("/") ? command.substring(1) : command;

         try {
            networkHandler.method_45730(payload);
         } catch (Throwable var4) {
            networkHandler.method_45729(command);
         }

      }
   }

   private void resetModeState() {
      this.activeMode = (String)this.mode.getValue();
      this.state = this.mode.is("Spawner") ? BoneDropper.State.SPAWNER_OPEN_MENU : BoneDropper.State.ORDERS_SEND_COMMAND;
      this.nextActionTime = 0L;
      this.boneCountBeforeDrop = 0;
      this.dropStartedAt = 0L;
      this.gridWasReady = false;
   }

   private void scheduleDelay() {
      this.nextActionTime = System.currentTimeMillis() + ((Integer)this.delay.getValue()).longValue();
   }

   private static enum State {
      SPAWNER_OPEN_MENU,
      SPAWNER_WAIT_MENU,
      SPAWNER_SCAN_GRID,
      SPAWNER_CLICK_DROPPER,
      SPAWNER_WAIT_DROP_CONFIRM,
      SPAWNER_DONE,
      ORDERS_SEND_COMMAND,
      ORDERS_WAIT_MENU,
      ORDERS_CLICK_CHEST_ONE,
      ORDERS_CLICK_BONE,
      ORDERS_CLICK_CHEST_TWO,
      ORDERS_CLICK_DROPPER_ONE,
      ORDERS_CLICK_ARROW,
      ORDERS_CLICK_DROPPER_TWO;

      // $FF: synthetic method
      private static State[] $values() {
         return new State[]{SPAWNER_OPEN_MENU, SPAWNER_WAIT_MENU, SPAWNER_SCAN_GRID, SPAWNER_CLICK_DROPPER, SPAWNER_WAIT_DROP_CONFIRM, SPAWNER_DONE, ORDERS_SEND_COMMAND, ORDERS_WAIT_MENU, ORDERS_CLICK_CHEST_ONE, ORDERS_CLICK_BONE, ORDERS_CLICK_CHEST_TWO, ORDERS_CLICK_DROPPER_ONE, ORDERS_CLICK_ARROW, ORDERS_CLICK_DROPPER_TWO};
      }
   }

   private static enum SlotType {
      BONE,
      CHEST,
      DROPPER,
      ARROW;

      // $FF: synthetic method
      private static SlotType[] $values() {
         return new SlotType[]{BONE, CHEST, DROPPER, ARROW};
      }
   }
}
