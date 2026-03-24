package com.mx.pagos.DTOs;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.mx.pagos.Entity.EEstado;
import com.mx.pagos.Entity.EMetodo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;



@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class PagoResponse {

    private Integer pedidoId;
    private EMetodo metodo;
    private LocalDateTime fechaPago;
    private BigDecimal monto;
    private EEstado estado;


}
