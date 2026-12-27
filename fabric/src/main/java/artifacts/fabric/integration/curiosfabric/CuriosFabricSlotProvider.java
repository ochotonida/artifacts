package artifacts.fabric.integration.curiosfabric;

import artifacts.equipment.EquipmentSlotProvider;
import dev.arakiel.curiosfabric.api.CuriosApi;
import dev.arakiel.curiosfabric.api.SlotContext;
import dev.arakiel.curiosfabric.api.type.capability.ICuriosItemHandler;
import dev.arakiel.curiosfabric.api.type.inventory.ICurioStacksHandler;
import dev.arakiel.curiosfabric.api.type.inventory.IDynamicStackHandler;
import net.minecraft.core.NonNullList;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;

import java.util.Map;
import java.util.Optional;
import java.util.function.BiFunction;

public class CuriosFabricSlotProvider implements EquipmentSlotProvider {

    @Override
    public <T> T reduceEquipment(LivingEntity entity, T init, BiFunction<ItemStack, T, T> f) {
        Optional<ICuriosItemHandler> itemHandler = CuriosApi.getCuriosInventory(entity);
        if (itemHandler.isPresent()) {
            ICuriosItemHandler handler = itemHandler.get();
            for (Map.Entry<String, ICurioStacksHandler> entry : handler.getCurios().entrySet()) {
                IDynamicStackHandler stacks = entry.getValue().getStacks();
                for (int i = 0; i < stacks.getSlots(); i++) {
                    if (!handler.isSlotActive(entry.getKey(), i)) {
                        continue;
                    }
                    ItemStack stack = stacks.getStackInSlot(i);
                    if (!stack.isEmpty()) {
                        init = f.apply(stack, init);
                    }
                }
            }
        }
        return init;
    }

    @Override
    public boolean tryEquipItem(LivingEntity entity, ItemStack stack) {
        Optional<ICuriosItemHandler> optional = CuriosApi.getCuriosInventory(entity);
        if (optional.isPresent()) {
            ICuriosItemHandler handler = optional.get();
            for (Map.Entry<String, ICurioStacksHandler> entry : handler.getCurios().entrySet()) {
                String identifier = entry.getKey();
                ICurioStacksHandler stacksHandler = entry.getValue();
                IDynamicStackHandler stacks = stacksHandler.getStacks();
                NonNullList<Boolean> renderStates = stacksHandler.getRenders();

                for (int i = 0; i < stacks.getSlots(); i++) {
                    if (!handler.isSlotActive(identifier, i) || !stacks.getStackInSlot(i).isEmpty()) {
                        continue;
                    }
                    boolean visible = renderStates.size() <= i || renderStates.get(i);
                    SlotContext slotContext = new SlotContext(identifier, entity, i, false, visible);
                    if (stacks.isItemValid(i, stack)) {
                        handler.setEquippedCurio(identifier, i, stack);
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
