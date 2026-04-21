package appointment;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Date;

public class AppointmentServiceTest {

    @Test
    public void testAddAppointment() {
        AppointmentService service = new AppointmentService();
        Date futureDate = new Date(System.currentTimeMillis() + 86400000);
        Appointment appointment = new Appointment("3001", futureDate, "Doctor appointment");

        service.addAppointment(appointment);

        assertEquals(appointment, service.getAppointmentById("3001"));
    }

    @Test
    public void testAddDuplicateAppointmentIdFails() {
        AppointmentService service = new AppointmentService();
        Date futureDate = new Date(System.currentTimeMillis() + 86400000);

        Appointment appointment1 = new Appointment("3001", futureDate, "Doctor appointment");
        Appointment appointment2 = new Appointment("3001", futureDate, "Dentist appointment");

        service.addAppointment(appointment1);

        assertThrows(IllegalArgumentException.class, () -> {
            service.addAppointment(appointment2);
        });
    }

    @Test
    public void testDeleteAppointment() {
        AppointmentService service = new AppointmentService();
        Date futureDate = new Date(System.currentTimeMillis() + 86400000);
        Appointment appointment = new Appointment("3001", futureDate, "Doctor appointment");

        service.addAppointment(appointment);
        service.deleteAppointment("3001");

        assertThrows(IllegalArgumentException.class, () -> {
            service.getAppointmentById("3001");
        });
    }

    @Test
    public void testDeleteNonexistentAppointmentFails() {
        AppointmentService service = new AppointmentService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteAppointment("9999");
        });
    }
    
    @Test
    public void testAddNullAppointmentFails() {
        AppointmentService service = new AppointmentService();

        assertThrows(IllegalArgumentException.class, () -> {
            service.addAppointment(null);
        });
    }
}