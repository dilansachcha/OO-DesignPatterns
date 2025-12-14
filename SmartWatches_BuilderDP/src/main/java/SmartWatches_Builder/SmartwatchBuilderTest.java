package SmartWatches_Builder;

public class SmartwatchBuilderTest {

    public static void main(String[] args) {

        Smartwatch watch1 = new SmartwatchBuilder()
                .setBrand("Nothing Tech")
                .setModel("CMF Watch Pro")
                .setHeartRateSensor(true)
                .setGPS(true)
                .setScreenSize(1.5)
                .setStrapType("Silicone")
                .setPrice(12500.00)
                .build();

        Smartwatch watch2 = new SmartwatchBuilder()
                .setBrand("Motorola")
                .setModel("Moto Watch 100")
                .setHeartRateSensor(false)
                .setScreenSize(1.2)
                .setPrice(8800.00)
                .build();

        watch1.showDetails();
        watch2.showDetails();
    }
}
