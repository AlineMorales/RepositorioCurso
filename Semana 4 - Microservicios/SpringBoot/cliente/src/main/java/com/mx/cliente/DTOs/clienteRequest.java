package com.mx.cliente.DTOs;
/*DTO para la captura dde datos del cliente
esta clase se encragara de la validacion de entrafa meiendate anotaciones*/

import java.time.LocalDateTime;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Builder//oermitir construit objetos usando el patron del builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class clienteRequest {


    @NotBlank(message = "El nombre es obligaorio") //no permite nulos, espacios en blanco o string vacios
    @Size(min = 1, max = 100, message = "El nombre no puede tener mas de 100 caracteres")
    @Pattern(regexp = "^[a-zA-ZñÑáéíóúÁÉÍÓÚüÜ ]+$", message = "El nombre solo puede contener letras y espacios")
    private String nombre;
    @NotBlank(message = "El apellido es obligaorio") //no permite nulos, espacios en blanco o string vacios
    @Size(min = 1, max = 100, message = "El apellido no puede tener mas de 100 caracteres")
    @Pattern(regexp = "^[a-zA-ZñÑáéíóúÁÉÍÓÚüÜ ]+$", message = "El apellido solo puede contener letras y espacios")
    private String apellido;
    @NotBlank(message = "El email es obligatorio")
    @Email(message = "Email no valido") //verifica que el fromato sea usuario@dominio.com
    private String email;
    @NotBlank(message = "El telefono es obligatorio")
    @Pattern(regexp = "\\d{10}", message = "El telefono debe contener 10 digitos")
    private String telefono;
    @NotBlank(message = "La calle es obligaoria") //no permite nulos, espacios en blanco o string vacios
    @Size(min = 1, max = 100, message= "La calle no puede tener mas de 100 caracteres")
    @Pattern(regexp = "^[a-zA-ZñÑáéíóúÁÉÍÓÚüÜ ]+$", message = "La calle solo puede contener letras y espacios")
    private String calle;
    @NotBlank(message = "La colonia es obligaoria") //no permite nulos, espacios en blanco o string vacios
    @Size(min = 1, max = 100, message= "La colonia no puede tener mas de 100 caracteres")
    @Pattern(regexp = "^[a-zA-ZñÑáéíóúÁÉÍÓÚüÜ ]+$", message = "La colonia solo puede contener letras y espacios")
    private String colonia;
    @Size(max = 20, message = "El numero no puede contener mas de 20 caracteres")
    @Pattern(regexp = "\\d*", message = "El numero experior solo puede conetener digitos")
    private String numero;
    //fecha de borrado(usualmente no se recibve del cliente pero se ecribe para el mapea)
    private LocalDateTime deleteAt;


}
