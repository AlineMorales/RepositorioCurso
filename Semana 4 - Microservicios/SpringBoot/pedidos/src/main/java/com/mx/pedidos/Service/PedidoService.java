package com.mx.pedidos.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.pedidos.DTOs.PagoDTO;
import com.mx.pedidos.DTOs.PedidoRequest;
import com.mx.pedidos.DTOs.PedidoResponse;
import com.mx.pedidos.Entity.Pedido;
import com.mx.pedidos.Exceptions.BusinessException;
import com.mx.pedidos.FeignConfig.PedidoFeignConfig;
import com.mx.pedidos.Repository.PedidoRepository;

import jakarta.transaction.Transactional;

@Service
public class PedidoService {
    @Autowired
    private PedidoRepository repository;

    @Transactional
    public PedidoResponse createP(PedidoRequest request) {

        Pedido pedido = new Pedido();
        pedido.setClienteId(request.getClienteId());
        pedido.setTotal(request.getTotal());
        pedido.setEstado(request.getEstado());

        Pedido guardado = repository.save(pedido);
        return mapToResponse(guardado);

    }

    @Transactional
    public List<PedidoResponse> readP() {
        return repository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public PedidoResponse findP(Integer id) {
        Pedido pedido = repository.findById(id)
                .orElseThrow(() -> new BusinessException("Pedido no encontrado con el id: " + id));
        return mapToResponse(pedido);
    }

    @Transactional
    public List<PedidoResponse> findByCliente(Integer clienteId){
        return repository.findByClienteId(clienteId)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public PedidoResponse updateP(Integer id, PedidoRequest request){
        Pedido pedido = repository.findById(id)
                .orElseThrow(()-> new BusinessException("Pedido  no encontrado con el id: " + id));
        
        pedido.setClienteId(request.getClienteId());
        pedido.setTotal(request.getTotal());
        pedido.setEstado(request.getEstado());

        Pedido actualizado = repository.save(pedido);
        return mapToResponse(actualizado);
    }

    @Transactional
    public void deleteP(Integer id){
        if(!repository.existsById(id)){
            throw new BusinessException("Pedido no encontrado con el id: " + id);
        }
        repository.deleteById(id);
    }

    @Autowired
    private PedidoFeignConfig pedidoFC;
    public Map<String, Object> pagoDetalles(Integer pedidoId){
        Map<String, Object> detalles = new HashMap<>();

        if(!repository.existsById(pedidoId)){
            throw new BusinessException("Pedido no existente con el id: " + pedidoId);
        }else{
            
            List<PagoDTO> pagos = pedidoFC.listarPPedidos(pedidoId);
            if (pagos.isEmpty()) {
                detalles.put("mensaje Pagos", "No hay un pago disponible");
                
            }else{
                detalles.put("Pedido info", repository.findById(pedidoId));
                detalles.put("Informacion Pago: ", pagos);
            }
        }
        return detalles;

    }

    /* maptoresponse */
    private PedidoResponse mapToResponse(Pedido pedido) {
        return PedidoResponse.builder()
                .idPedido(pedido.getIdPedido())
                .clienteId(pedido.getClienteId())
                .fechaPedido(pedido.getFechaPedido())
                .total(pedido.getTotal())
                .estado(pedido.getEstado())
                .build();
    }

}
