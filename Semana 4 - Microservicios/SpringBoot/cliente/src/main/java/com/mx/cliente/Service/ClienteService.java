package com.mx.cliente.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.mx.cliente.DTOs.PedidoDTO;
import com.mx.cliente.DTOs.clienteRequest;
import com.mx.cliente.DTOs.clienteResponse;
import com.mx.cliente.Entity.Cliente;
import com.mx.cliente.Exceptions.BusinessExcepction;
import com.mx.cliente.Repository.ClienteRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor // genera el constructro para la inyeccion de dependecnacias
public class ClienteService {

    private final ClienteRepository clienteRepository;

    @Transactional // asefur que la oprecion sea automatica
    public clienteResponse createCliente(clienteRequest request) {
        // validar no pueden existri dos clientes con el mismo correo
        if (clienteRepository.existsByEmail(request.getEmail())) {
            throw new BusinessExcepction("El email ya esta registrado");
        }
        // mapeo manual del clienteRequest(DTO) a la entidad
        Cliente cliente = new Cliente();
        cliente.setNombre(request.getNombre());
        cliente.setApellido(request.getApellido());
        cliente.setEmail(request.getEmail());
        cliente.setTelefono(request.getTelefono());
        cliente.setCalle(request.getCalle());
        cliente.setColonia(request.getColonia());
        cliente.setNumero(request.getNumero());

        Cliente clienteGuardado = clienteRepository.save(cliente);
        return mapToResponse(clienteGuardado); // retornamos el DTO de respuesta
    }

    // metodo que obtendra todos los clientes que no han sido borrados logicamente
    @Transactional
    public List<clienteResponse> readClientes() {
        return clienteRepository.findAll()
                .stream()
                .map(this::mapToResponse)// tranfroma cada entidad a clienteResponse
                .collect(Collectors.toList());
    }

    // buscar un cliente por id
    @Transactional
    public clienteResponse findCliente(Integer id) {
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new BusinessExcepction("Cliente no encontrado por el id: " + id));
        return mapToResponse(cliente);
    }

    // buscar el elemento y si existe edita
    @Transactional
    public clienteResponse updateCliente(Integer id, clienteRequest request) {
        // varificar si existe por id
        Cliente cliente = clienteRepository.findById(id)
                .orElseThrow(() -> new BusinessExcepction("Cliente no encontrado por el id: " + id));

        // validar que el nuevo email no pertenezaca
        if (!cliente.getEmail().equals(request.getEmail()) &&
                clienteRepository.existsByEmail(request.getEmail())) {
            throw new BusinessExcepction("El email ya esta registrado por otro cliente");
        }
        cliente.setNombre(request.getNombre());
        cliente.setApellido(request.getApellido());
        cliente.setEmail(request.getEmail());
        cliente.setTelefono(request.getTelefono());
        cliente.setCalle(request.getCalle());
        cliente.setColonia(request.getColonia());
        cliente.setNumero(request.getNumero());

        Cliente actulizado = clienteRepository.save(cliente);
        return mapToResponse(actulizado);
    }

    /*
     * usando data jpa, si vamos a relizar una sentencia de delete, y hibernate lo
     * procesara como delete, pero las
     * anotaciones @SqlDelete interceptara esa peticion y remplazara por UPDATE y
     * agregara una fecha al campo DELETE_AT
     * el resultado es, el registro sigue ahi pero ahora con el campo de DELETE_AT
     * con el registro de cuando fue modificado
     * y ahora @SQLREstriction: por cada vez que se rea;ize un select(findALL)
     * hibernate añade automaticamente un
     * SELECT * FROM CLIENTES WHERE DELETE_AT IS NULL a todas la consultas sql
     */
    @Transactional
    public void deleteCliente(Integer id) {
        if (!clienteRepository.existsById(id)) {
            throw new BusinessExcepction("Cliente no encontrado con id: " + id);
        }
        clienteRepository.deleteById(id);
    }

    @Autowired
    private RestTemplate restTemplate;

    @SuppressWarnings("unchecked")
    public List<PedidoDTO> listarPedidoDTOs(Integer clienteId) {
        List<PedidoDTO> pedidoDTOs = restTemplate.getForObject(
                "http://localhost:8012/Pedidos/listarPCliente/" + clienteId,
                List.class);
        return pedidoDTOs;
        // hacer peticion a la ruta de pedidos para poder mostrar desde clientes, cuales
        // son sus pedidos registrados
    }

    public Map<String, Object> Detalle(Integer clienteId) {
        Map<String, Object> detalles = new HashMap<>();
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new BusinessExcepction("cliente no encontrado por id " + clienteId));
        detalles.put("Cliente", cliente);
        List<PedidoDTO> pedidos = listarPedidoDTOs(clienteId);
        if(pedidos.isEmpty()){
            detalles.put("pedidos mensaje", "No hay pedidospara este cliente");
        }else{
            detalles.put("Pedidos", pedidos);
        }
        return detalles;
    }

    /*
     * metodo euxiliar para convertir una entidad en un DTO de Respuesta
     * mantener limipiar la logica de los metodos publicos
     */
    private clienteResponse mapToResponse(Cliente cliente) {
        return clienteResponse.builder()
                .idCliente(cliente.getIdCliente())
                .nombre(cliente.getNombre())
                .apellido(cliente.getApellido())
                .email(cliente.getEmail())
                .telefono(cliente.getTelefono())
                .calle(cliente.getCalle())
                .colonia(cliente.getColonia())
                .numero(cliente.getNumero())
                .build();
    }

}
