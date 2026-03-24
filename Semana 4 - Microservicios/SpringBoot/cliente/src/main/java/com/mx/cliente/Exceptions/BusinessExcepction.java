package com.mx.cliente.Exceptions;

public class BusinessExcepction extends RuntimeException{
    public BusinessExcepction(String message){
        super(message);
        //pasamos el mensaje de la clase padre poara que este disponible en un e.getMessage
    }

    /*excecpcion personalizada para errores de reglas de negocio
    hereda de RunTima excepction, para que no sea no sea obligatorio usar tryCatch a menos sea necesario */

}
