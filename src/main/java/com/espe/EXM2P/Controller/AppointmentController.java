package com.espe.EXM2P.Controller;
import com.espe.EXM2P.Model.Appointment;
import com.espe.EXM2P.Service.AppointmentService;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentService service;

    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @GetMapping
    public Flux<Appointment> getAppointments(){

        return service.getValidAppointments();
    }

    @GetMapping("/{id}")
    public Mono<Appointment> findById(
            @PathVariable String id){

        return service.findById(id);
    }

}
