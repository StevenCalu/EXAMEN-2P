package com.espe.EXM2P;
import com.espe.EXM2P.Model.Appointment;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class AppointmentTest {

    @Test
    public void getters_constructor_devuelvenValoresCorrectos(){

        // Arrange

        List<String> emails = new ArrayList<>();
        emails.add("correo@gmail.com");

        Appointment appointment =
                new Appointment("C01", "Steven", "Cardiologia", 50.00, emails);

        // Act

        emails.add("otro@gmail.com");

        // Assert

        assertEquals("C01", appointment.getId());
        assertEquals("Steven", appointment.getPatientName());
        assertEquals("Cardiologia", appointment.getSpecialty());
        assertEquals(Double.valueOf(50.00), appointment.getCostUsd());

        assertEquals(1, appointment.getNotifyEmails().size());

        assertNotSame(emails, appointment.getNotifyEmails());
    }

}
