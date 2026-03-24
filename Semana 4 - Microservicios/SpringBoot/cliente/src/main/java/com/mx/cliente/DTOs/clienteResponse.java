package com.mx.cliente.DTOs;
/*es el DTO de salida para la entidad de cliente 
se utilizapara devolver la infromacion al cliente/front-end tras una consulta */

import java.time.LocalDateTime;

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
public class clienteResponse {

    private Integer idCliente;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private String calle;
    private String colonia;
    private String numero;
    private LocalDateTime deleteAt;


}
