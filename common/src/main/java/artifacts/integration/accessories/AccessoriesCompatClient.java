package artifacts.integration.accessories;

import artifacts.equipment.client.EquipmentRenderingManager;
import artifacts.integration.ModCompat;

public class AccessoriesCompatClient {

    public static void setup() {
        if (!ModCompat.CURIOSFABRIC_COMPAT.isLoaded()) {
            EquipmentRenderingManager.register(new AccessoriesRenderingHandler());
        }
    }
}
