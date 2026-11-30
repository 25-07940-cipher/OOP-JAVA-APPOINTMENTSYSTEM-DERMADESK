import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BookingManager {
    private final List<Appointment> appointments = new ArrayList<>();

    public List<Appointment> getAppointments() {
        return Collections.unmodifiableList(appointments);
    }

    public boolean checkAvailability(LocalDate date, LocalTime time, Service service,
                                    Appointment ignore) {
        LocalDateTime newStart = LocalDateTime.of(date, time);
        LocalDateTime newEnd = newStart.plusMinutes(service.getDuration());
        for (Appointment appointment : appointments) {
            if (appointment == ignore || !isActive(appointment.getStatus())) continue;
            LocalDateTime oldStart = LocalDateTime.of(appointment.getDate(), appointment.getTime());
            LocalDateTime oldEnd = oldStart.plusMinutes(appointment.getService().getDuration());
            if (newStart.isBefore(oldEnd) && oldStart.isBefore(newEnd)) return false;
        }
        return true;
    }

    public Appointment bookAppointment(String customer, Service service, LocalDate date,
                                       LocalTime time) {
        if (customer == null || customer.trim().isEmpty())
            throw new IllegalArgumentException("Please enter your name.");
        if (service == null || !service.isAvailable())
            throw new IllegalArgumentException("There are no available services.");
        validateFutureDate(date);
        if (!checkAvailability(date, time, service, null))
            throw new IllegalArgumentException("That schedule is already occupied. Please choose another time.");
        Appointment appointment = createAppointment(customer.trim(), service, date, time, "Pending");
        appointments.add(appointment);
        return appointment;
    }

    public Appointment createAppointment(String customer, Service service, LocalDate date,
                                         LocalTime time, String status) {
        int nextId = 1;
        for (Appointment appointment : appointments)
            nextId = Math.max(nextId, appointment.getId() + 1);
        return Appointment.createAppointment(nextId, customer, service, date, time, status);
    }

    public void updateStatus(int appointmentId, String status) {
        findAppointment(appointmentId).updateStatus(status);
    }

    public void rescheduleAppointment(int appointmentId, LocalDate newDate, LocalTime newTime) {
        Appointment appointment = findAppointment(appointmentId);
        validateFutureDate(newDate);
        if (!checkAvailability(newDate, newTime, appointment.getService(), appointment))
            throw new IllegalArgumentException("That schedule conflicts with another active appointment.");
        appointment.setDate(newDate);
        appointment.setTime(newTime);
        appointment.setStatus("Rescheduled");
    }

    public Appointment findAppointment(int id) {
        for (Appointment appointment : appointments)
            if (appointment.getId() == id) return appointment;
        throw new IllegalArgumentException("Appointment was not found.");
    }

    private boolean isActive(String status) {
        return status.equals("Pending") || status.equals("Confirmed") || status.equals("Rescheduled");
    }

    private void validateFutureDate(LocalDate date) {
        if (date.isBefore(LocalDate.now()))
            throw new IllegalArgumentException("Please choose today or a future date.");
    }
}
