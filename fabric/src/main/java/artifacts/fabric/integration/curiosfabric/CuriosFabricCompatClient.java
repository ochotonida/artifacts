package artifacts.fabric.integration.curiosfabric;

import artifacts.equipment.client.EquipmentRenderingManager;

public class CuriosFabricCompatClient {

    public static void setup() {
        EquipmentRenderingManager.register(new CuriosFabricRenderingHandler());
    }
}
