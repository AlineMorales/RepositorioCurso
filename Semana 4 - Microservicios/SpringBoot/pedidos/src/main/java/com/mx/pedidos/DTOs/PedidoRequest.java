package com.mx.pedidos.DTOs;

import java.math.BigDecimal;

import com.mx.pedidos.Entity.estadoEnum;

import jakarta.validation.constraints.NotNull;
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
public class PedidoRequest {

    @NotNull(message = "El id del Cliente no debe ir vacio")
    private Integer clienteId;
    @NotNull(message = "El total no debe ir vacio")
    private BigDecimal total;
    @NotNull(message = "El estado del pedido es obligatorio")
   // @Pattern(regexp = "PENDIENTE|PROCESANDO|ENTREGADO|CANCELADO", message = "El estado solo puede ser : PENDIENTE, PROCESANDO, ENTREGADO, CANCELADO")
    private estadoEnum estado;

}
