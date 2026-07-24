package com.espe.EXM2P;
import com.espe.EXM2P.Model.Appointment;
import com.espe.EXM2P.Service.AppointmentService;
import org.junit.Test;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

public class AppointmentServiceTest {

    @Test
    public void getValidAppointments_debeEmitirSoloLasTresValidas(){

        // Arrange

        AppointmentService service =
                new AppointmentService();

        // Act

        Flux<Appointment> flujo =
                service.getValidAppointments();

        // Assert

        StepVerifier.create(flujo)
                .expectNextCount(3)
                .verifyComplete();
    }

    @Test
    public void defaultIfEmpty_debeEmitirUnaCita(){

        // Arrange

        AppointmentService service =
                new AppointmentService();

        // Act

        Flux<Appointment> flujo =
                service.getOnlyInvalidAppointments();

        // Assert

        StepVerifier.create(flujo)
                .expectNextCount(1)
                .verifyComplete();
    }

    @Test
    public void findById_inexistente_debeRetornarError(){

        // Arrange

        AppointmentService service =
                new AppointmentService();

        // Act

        Mono<Appointment> mono =
                service.findById("XX");

        // Assert

        StepVerifier.create(mono)
                .expectError(RuntimeException.class)
                .verify();
    }

}