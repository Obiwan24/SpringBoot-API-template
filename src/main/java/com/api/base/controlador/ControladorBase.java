package com.api.base.controlador;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/health")
public class ControladorBase {
    @GetMapping
    public String check() {
        return "API funcionando";
    }
}
