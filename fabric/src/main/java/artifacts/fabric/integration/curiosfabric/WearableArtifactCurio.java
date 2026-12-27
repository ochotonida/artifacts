package artifacts.fabric.integration.curiosfabric;

import artifacts.item.WearableArtifactItem;
import artifacts.registry.ModDataComponents;
import artifacts.util.DamageSourceHelper;
import dev.arakiel.curiosfabric.api.SlotContext;
import dev.arakiel.curiosfabric.api.type.capability.ICurio;
import dev.arakiel.curiosfabric.api.type.capability.ICurioItem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.item.ItemStack;

public record WearableArtifactCurio(WearableArtifactItem item) implements ICurioItem {

    @Override
    public ICurio.DropRule getDropRule(SlotContext slotContext, DamageSource source, boolean recentlyHit, ItemStack stack) {
        if (DamageSourceHelper.shouldDestroyWornItemsOnDeath(slotContext.entity())) {
            return ICurio.DropRule.DESTROY;
        }
        return ICurioItem.super.getDropRule(slotContext, source, recentlyHit, stack);
    }

    @Override
    public boolean canEquipFromUse(SlotContext slotContext, ItemStack stack) {
        return !stack.has(DataComponents.FOOD);
    }

    @Override
    public ICurio.SoundInfo getEquipSound(SlotContext slotContext, ItemStack stack) {
        SoundEvent soundEvent = stack.get(ModDataComponents.EQUIP_SOUND.get());
        if (soundEvent != null) {
            return new ICurio.SoundInfo(soundEvent, 1, 1);
        }
        return ICurioItem.super.getEquipSound(slotContext, stack);
    }
}
