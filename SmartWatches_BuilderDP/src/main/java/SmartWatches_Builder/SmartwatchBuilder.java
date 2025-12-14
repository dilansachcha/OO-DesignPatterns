package SmartWatches_Builder;

public class SmartwatchBuilder {
    private String brand;
    private String model;
    private boolean heartRateSensor;
    private boolean gps;
    private double screenSize;
    private String strapType;
    private double price;

    public SmartwatchBuilder setBrand(String brand) {
        this.brand = brand;
        return this;
    }

    public SmartwatchBuilder setModel(String model) {
        this.model = model;
        return this;
    }

    public SmartwatchBuilder setHeartRateSensor(boolean heartRateSensor) {
        this.heartRateSensor = heartRateSensor;
        return this;
    }

    public SmartwatchBuilder setGPS(boolean gps) {
        this.gps = gps;
        return this;
    }

    public SmartwatchBuilder setScreenSize(double screenSize) {
        this.screenSize = screenSize;
        return this;
    }

    public SmartwatchBuilder setStrapType(String strapType) {
        this.strapType = strapType;
        return this;
    }

    public SmartwatchBuilder setPrice(double price) {
        this.price = price;
        return this;
    }

    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public boolean hasHeartRateSensor() {
        return heartRateSensor;
    }

    public boolean hasGPS() {
        return gps;
    }

    public double getScreenSize() {
        return screenSize;
    }

    public String getStrapType() {
        return strapType;
    }

    public double getPrice() {
        return price;
    }

    public Smartwatch build() {
        return new Smartwatch(this);
    }
}

