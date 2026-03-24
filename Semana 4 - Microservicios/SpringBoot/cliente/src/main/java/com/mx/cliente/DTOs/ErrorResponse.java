package com.mx.cliente.DTOs;

import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class ErrorResponse {

    private String timestamp; //fecha y hpra del error fromateada  string
    private int status; //codigo de estado http;
    private String message; //descripcion general del error
    private Map<String, String> errors; //mapa detallado de errores de validacion
    //La llave seule ser el campo ( eje: email)
    //el valor es el mensaseje del error(eje: emial invalido)

}
