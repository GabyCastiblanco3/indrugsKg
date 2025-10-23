package com.indrugs.indrugs.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CategoriasController {

    @GetMapping("/control")
    public String controlMedicacion() {
        return "control"; // control.html
    }

    @GetMapping("/pqrs")
    public String pqrs() {
        return "pqrs"; // pqrs.html
    }

    @GetMapping("/entrega")
    public String entrega() {
        return "entrega"; // entrega.html
    }
}
