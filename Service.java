public class Service {
    private final int serviceId;
    private String serviceName;
    private String description;
    private double price;
    private int durationMinutes;
    private boolean isAvailable;

    public Service(int serviceId, String serviceName, String description, double price,
                   int durationMinutes, boolean isAvailable) {
        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.description = description;
        this.price = price;
        this.durationMinutes = durationMinutes;
        this.isAvailable = isAvailable;
    }

    public int getServiceId() { return serviceId; }
    public String getName() { return serviceName; }
    public String getDescription() { return description; }
    public double getPrice() { return price; }
    public int getDuration() { return durationMinutes; }
    public int getDurationMinutes() { return durationMinutes; }
    public boolean isAvailable() { return isAvailable; }

    public void updateService(String serviceName, String description, double price,
                              int durationMinutes, boolean isAvailable) {
        this.serviceName = serviceName;
        this.description = description;
        updatePrice(price);
        this.durationMinutes = durationMinutes;
        this.isAvailable = isAvailable;
    }

    public void updatePrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Price must be 0 or higher.");
        this.price = price;
    }

    public void setAvailable(boolean available) { this.isAvailable = available; }

    public String displayDetails() {
        return serviceName + " - ₱" + String.format("%.2f", price)
                + " (" + durationMinutes + " minutes)";
    }
}
