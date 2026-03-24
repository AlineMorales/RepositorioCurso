package com.mx.cliente.Handlers;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.mx.cliente.DTOs.ErrorResponse;
import com.mx.cliente.Exceptions.BusinessExcepction;

import jakarta.validation.ConstraintViolationException;

@ControllerAdvice // controlador global de expciones, interpceptar errores en cuqluier cualquier contralador 
//para devolver una respuesta estadarizada el cliente
public class GlobalExceptionHandler {

    //formato de fechga estandar parra lo errores
    private static final DateTimeFormatter DATE_FORMATER =  DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    /*caputarar errores de validacion de spring (@Valid @RequestBody)
    ocurre cuando un JSON NO CUMPLE CON LA REGLAS DEL DTO(@NotBlank) */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException ex){
        Map<String, String> errores = new HashMap<>();

        ex.getBindingResult().getAllErrors().forEach(error -> {
            String errorName = ((FieldError) error).getField();
            String errroMessage = error.getDefaultMessage();
            errores.put(errorName, errroMessage);
        });

        ErrorResponse errorResponse = ErrorResponse.builder()
            .timestamp(LocalDateTime.now().format(DATE_FORMATER))
            .status(HttpStatus.BAD_REQUEST.value())
            .message("Error de validacion en los campos")
            .errors(errores)
            .build();
        return ResponseEntity.badRequest().body(errorResponse);
    }

    /*capturar violaciones de restricciones den paramtros directos @Pathvariable o RequestParam */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<ErrorResponse> handleConstraintViolationExcpetion(ConstraintViolationException ex){
        Map<String, String> errors = new HashMap<>();

        ex.getConstraintViolations().forEach(violation -> {
            String errorName = extractFieldName(violation.getPropertyPath().toString());
            String errorMessage = violation.getMessage();
            errors.put(errorName, errorMessage);
        });

        ErrorResponse errorResponse = ErrorResponse.builder()
            .timestamp(LocalDateTime.now().format(DATE_FORMATER))
            .status(HttpStatus.BAD_REQUEST.value())
            .message("Error de validacion de paramtros")
            .errors(errors)
            .build();
        return ResponseEntity.badRequest().body(errorResponse);
    }

    //menejar la exception personalizada  de la logica de negocios 
    @ExceptionHandler(BusinessExcepction.class)
    public ResponseEntity<ErrorResponse> handleBusinessExceptcion(BusinessExcepction ex){

        ErrorResponse errorResponse = ErrorResponse.builder()
            .timestamp(LocalDateTime.now().format(DATE_FORMATER))
            .status(HttpStatus.BAD_REQUEST.value())
            .message(ex.getMessage())
            .build();
        return ResponseEntity.badRequest().body(errorResponse);
    }

    //manejo de error cuando el JSON no este bien formato(falta de una llave, una coma)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleHttpMessageNotReadable(HttpMessageNotReadableException ex){

        ErrorResponse errorResponse = ErrorResponse.builder()
            .timestamp(LocalDateTime.now().format(DATE_FORMATER))
            .status(HttpStatus.BAD_REQUEST.value())
            .message("Error en el formato de peticion")
            .errors(Map.of("error", "El cuerpo de la peticion no es valido"))
            .build();
        return ResponseEntity.badRequest().body(errorResponse);
    }

    /*Red de seguridad para cualquier otro error no previsto(nullPointerExceptcion) devuelva un error 500 para no 
    exponer dettales tecnicos al cliente */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericExceptions(Exception ex){

        ex.printStackTrace(); //impimer el stacktrace en la consola del servidor para que el dev pueda resolverlos

        ErrorResponse errorResponse = ErrorResponse.builder()
            .timestamp(LocalDateTime.now().format(DATE_FORMATER))
            .status(HttpStatus.INTERNAL_SERVER_ERROR.value())
            .message("Error interno del servidor")
            .build();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }


//metodo auxiliar para limpiart el nombre del campo en errores de validacion, elimnado prefijosd de metodos o clas
    private String extractFieldName(String propertyPath){
        if(propertyPath.contains(".")){
            return propertyPath.substring(propertyPath.lastIndexOf(".")+1);
        }
        return propertyPath;
    }
}
