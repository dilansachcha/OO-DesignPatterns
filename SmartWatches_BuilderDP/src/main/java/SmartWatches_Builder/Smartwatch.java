package SmartWatches_Builder;

public class Smartwatch {
    private final String brand;
    private final String model;
    private final boolean heartRateSensor;
    private final boolean gps;
    private final double screenSize;
    private final String strapType;
    private final double price;

    public Smartwatch(SmartwatchBuilder builder) {
        this.brand = builder.getBrand();
        this.model = builder.getModel();
        this.heartRateSensor = builder.hasHeartRateSensor();
        this.gps = builder.hasGPS();
        this.screenSize = builder.getScreenSize();
        this.strapType = builder.getStrapType();
        this.price = builder.getPrice();
    }

    public void showDetails() {
        System.out.println("Smartwatch Configuration:");
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Heart Rate Sensor: " + (heartRateSensor ? "Yes" : "No"));
        System.out.println("GPS: " + (gps ? "Yes" : "No"));
        System.out.println("Screen Size: " + screenSize + " inches");
        System.out.println("Strap Type: " + (strapType != null ? strapType : "Regular"));
        System.out.println("Price: Rs. " + price);
    }
}
