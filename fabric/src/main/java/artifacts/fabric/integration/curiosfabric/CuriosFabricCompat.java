package artifacts.fabric.integration.curiosfabric;

import artifacts.equipment.EquipmentSlotManager;
import artifacts.event.ArtifactHooks;
import artifacts.item.WearableArtifactItem;
import artifacts.platform.PlatformServices;
import dev.arakiel.curiosfabric.api.CuriosApi;
import dev.arakiel.curiosfabric.api.event.CurioChangeEvent;
import dev.arakiel.curiosfabric.api.event.CuriosEventBus;

public class CuriosFabricCompat {

    public static void registerItemBehaviors() {
        PlatformServices.getPlatformHelper().addItemRegistryCallback(item -> {
            if (item instanceof WearableArtifactItem wearableArtifactItem) {
                CuriosApi.registerCurio(item, new WearableArtifactCurio(wearableArtifactItem));
            }
        });
    }

    public static void setup() {
        EquipmentSlotManager.register(new CuriosFabricSlotProvider());
        CuriosEventBus.register(
                CurioChangeEvent.class,
                event -> ArtifactHooks.onItemChanged(event.getEntity(), event.getFrom(), event.getTo())
        );
    }
}
