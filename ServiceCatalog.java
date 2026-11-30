import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ServiceCatalog {
    private final List<Service> serviceList = new ArrayList<>();
    private int nextServiceId = 1;

    public ServiceCatalog() {
        addService("Basic Facial", "Basic skin cleansing and care", 500, 45, true);
        addService("Acne Treatment", "Basic acne care session", 800, 60, true);
        addService("Chemical Peel", "Skin exfoliation treatment", 1500, 60, true);
        addService("Skin Consultation", "Initial skin consultation", 300, 30, true);
    }

    public Service addService(String name, String description, double price,
                              int durationMinutes, boolean available) {
        if (name == null || name.trim().isEmpty() || description == null || description.trim().isEmpty())
            throw new IllegalArgumentException("Complete all service details.");
        if (price < 0 || durationMinutes <= 0)
            throw new IllegalArgumentException("Price must be 0 or higher and duration must be positive.");
        if (findServiceOrNull(name) != null)
            throw new IllegalArgumentException("That service already exists.");
        Service service = new Service(nextServiceId++, name.trim(), description.trim(), price,
                durationMinutes, available);
        serviceList.add(service);
        return service;
    }

    public void updateService(int serviceId, String name, String description, double price,
                              int durationMinutes, boolean available) {
        Service service = findServiceById(serviceId);
        if (name == null || name.trim().isEmpty() || description == null || description.trim().isEmpty())
            throw new IllegalArgumentException("Complete all service details.");
        if (price < 0 || durationMinutes <= 0)
            throw new IllegalArgumentException("Price must be 0 or higher and duration must be positive.");
        Service duplicate = findServiceOrNull(name);
        if (duplicate != null && duplicate.getServiceId() != serviceId)
            throw new IllegalArgumentException("That service already exists.");
        service.updateService(name.trim(), description.trim(), price, durationMinutes, available);
    }

    public Service findService(String name) {
        Service service = findServiceOrNull(name);
        if (service == null) throw new IllegalArgumentException("Selected service was not found.");
        return service;
    }

    public Service findServiceOrNull(String name) {
        for (Service service : serviceList)
            if (service.getName().equalsIgnoreCase(name)) return service;
        return null;
    }

    public Service findServiceById(int id) {
        for (Service service : serviceList)
            if (service.getServiceId() == id) return service;
        throw new IllegalArgumentException("Service was not found.");
    }

    public List<Service> getServices() {
        return Collections.unmodifiableList(serviceList);
    }

    public List<Service> displayServices() {
        return getServices();
    }
}
