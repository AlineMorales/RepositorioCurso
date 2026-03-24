package com.mx.cliente;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.List;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.mx.cliente.Controller.ClienteController;
import com.mx.cliente.DTOs.clienteResponse;
import com.mx.cliente.Entity.Cliente;
import com.mx.cliente.Service.ClienteService;

@WebMvcTest(ClienteController.class)
public class TestRestControllerMock {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ClienteService service;

    @Test
    void testListarClientes() throws Exception{
        //crear objetos simuldos
        Cliente cl1 = new Cliente(1, "Gabriel", "Jimenez", "gJimenez@gmail.com", "5267458547", "Libertadores", "Revolucion", "2043", null);
        Cliente cl2 = new Cliente(2, "jesus", "mendez","jMendez@gmail.com", "5214265897","mariposas","Las gaviotas","102", null);
        List<Cliente> clientes = List.of(cl1, cl2);

         List<clienteResponse> clientesResponse = clientes.stream()
            .map(this::mapToResponse)
            .collect(Collectors.toList());
    

        //simulacion: el ClienteService nos devulve la lista de clientes
        when(service.readClientes()).thenReturn(clientesResponse);

        //convetrie en json 
        ObjectMapper objectMapper = new ObjectMapper();
        String listaJson = objectMapper.writeValueAsString(clientesResponse);

        //realizar la peticon al endpoint de listar
        this.mockMvc.perform(get("/Cliente"))
        .andDo(print())//imprime en consola la lista de clientes
        .andExpect(status().isOk())//verifica que el estatus sea 200
        .andExpect(content().json(listaJson)); //verifica que la respuesta en json sea la eseorada 


    }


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
