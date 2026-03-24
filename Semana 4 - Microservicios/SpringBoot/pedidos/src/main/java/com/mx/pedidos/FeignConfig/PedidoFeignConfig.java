package com.mx.pedidos.FeignConfig;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
//es una anotacion para configurar a mi microservicio como cliente HTTP de otro
//micriservicio, me solicta el nombre, puerto y path del microservicio que consumira
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.mx.pedidos.DTOs.PagoDTO;
@FeignClient(name = "pagos", url = "http://localhost:8015/Pago")
public interface PedidoFeignConfig {

    @GetMapping("/listarPorPedido/{pedidoId}")
    public List<PagoDTO> listarPPedidos(@PathVariable Integer pedidoId);

}
