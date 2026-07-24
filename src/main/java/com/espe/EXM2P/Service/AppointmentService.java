package com.espe.EXM2P.Service;
import com.espe.EXM2P.Model.Appointment;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.List;

@Service
public class AppointmentService {

    /**
     * Se genera 5 citas en memoria con 3 citas válidas y 2 inválidas
     */
    private Flux<Appointment> getAppointments(){

        return Flux.just(

                new Appointment("C01", "Steven Martinez", "Cardiologia", 50.00, List.of("steven@gmail.com")),
                new Appointment("C02", "Ana Cacuango", "Pediatria", 80.00, List.of("ana@gmail.com")),
                new Appointment("C03", "German Negrete", "Dermatologia", 0.00, List.of("german@gmail.com")),
                new Appointment("A4", "Javier Checa", "Traumatologia", 120.00, List.of()),
                new Appointment("A5", "Silvia ROJAS", "Neurologia", 150.00, List.of("silvia@gmail.com"))
        );
    }

    public Flux<Appointment> getValidAppointments(){

        return getAppointments()
                // Se utilizo filter porque solo deja pasar a las citas validas.//
                .filter(a ->
                        a.getCostUsd() > 0 &&
                                !a.getNotifyEmails().isEmpty())

                // Se utilizo map para transformar la especialidad a mayúsculas//
                .map(a ->
                        new Appointment(a.getId(), a.getPatientName(), a.getSpecialty().toUpperCase(), a.getCostUsd(), a.getNotifyEmails()))

                // Se utilizo defaultIfEmpt para devolver la cita genérica//
                .defaultIfEmpty(
                        new Appointment("DEFAULT", "Sin citas", "GENERAL", 10.00, List.of("default@meditrack.com"))
                );
    }

    public Mono<Appointment> findById(String id){

        return getAppointments()

                // filter busca la cita cuando el ID coincide con lo solicitado

                .filter(a -> a.getId().equals(id))

                // next:Convierte el Flux en un Mono

                .next()

                // switchIfEmpty hace que si no existe una cita con ese ID devuelve un error.
                .switchIfEmpty(
                        Mono.error(
                                new RuntimeException("Cita no encontrada")
                        )
                );
    }


    public Flux<Appointment> getOnlyInvalidAppointments() {

        return Flux.just(

                        new Appointment("C01", "Steven", "", 0.0, List.of("steven@gmail.com")),
                        new Appointment("C02", "Silvia", "General", 50.0, List.of()
                        )

                )

                .filter(appointment ->
                        appointment.getCostUsd() > 0 &&
                                !appointment.getNotifyEmails().isEmpty()
                )

                .defaultIfEmpty(
                        new Appointment("DEFAULT", "Sin citas", "GENERAL", 1.0, List.of("default@gmail.com"))
                );
    }
}