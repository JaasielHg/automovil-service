package gt.edu.umg.automovil_microservice.controller;

import gt.edu.umg.automovil_microservice.entity.Automovil;
import gt.edu.umg.automovil_microservice.service.AutomovilService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/automovil")
@CrossOrigin(origins = "*")
public class AutomovilController {

    @Autowired
    private AutomovilService service;

    @GetMapping   // ← Este es el método devolverAutos
    public List<Automovil> devolverAutos() {
        return service.devolverAutos();
    }
}