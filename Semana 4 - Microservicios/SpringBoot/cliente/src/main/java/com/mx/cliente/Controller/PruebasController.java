package com.mx.cliente.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller//es igual que restcontroller, pq nos permite generar un controlador con 
//endpoints para consumir pero se usa cuando queremos retornar vsitas html, y se usa
//generalmente con Thymeleaf
public class PruebasController {

    @RequestMapping("/")
    public @ResponseBody String saludos(){
        return "Hola, mundo";
    }

}
