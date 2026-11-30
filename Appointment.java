import java.time.LocalDate;
import java.time.LocalTime;

public class Appointment {
    private final int appointmentId;
    private final String customer;
    private final Service service;
    private LocalDate appointmentDate;
    private LocalTime startTime;
    private String status;

    public Appointment(int appointmentId, String customer, Service service,
                       LocalDate appointmentDate, LocalTime startTime, String status) {
        this.appointmentId = appointmentId;
        this.customer = customer;
        this.service = service;
        this.appointmentDate = appointmentDate;
        this.startTime = startTime;
        this.status = status;
    }

    public static Appointment createAppointment(int appointmentId, String customer, Service service,
                                                LocalDate appointmentDate, LocalTime startTime, String status) {
        return new Appointment(appointmentId, customer, service, appointmentDate, startTime, status);
    }

    public int getId() { return appointmentId; }
    public int getAppointmentId() { return appointmentId; }
    public String getCustomer() { return customer; }
    public Service getService() { return service; }
    public LocalDate getDate() { return appointmentDate; }
    public LocalDate getAppointmentDate() { return appointmentDate; }
    public LocalTime getTime() { return startTime; }
    public LocalTime getStartTime() { return startTime; }
    public String getStatus() { return status; }

    public void setDate(LocalDate date) { this.appointmentDate = date; }
    public void setTime(LocalTime time) { this.startTime = time; }
    public void setStatus(String status) { this.status = status; }
    public void updateStatus(String status) { this.status = status; }

    public String getAppointmentDetails() {
        return "Appointment ID: " + appointmentId + ", Customer: " + customer
                + ", Service: " + service.getName() + ", Date: " + appointmentDate
                + ", Time: " + startTime + ", Status: " + status;
    }
}
