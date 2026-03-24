package com.mx.Cliente.Repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.mx.Cliente.Dominio.Cliente;

@Repository//indica que esta clase es im repositorio y contiene configuracion que puede ayudar a configurar otra clase
//se define como un bean y pasa a ser gestionado por el contendor de beans de Spring y ques depsues pueda ser inyectado
//en otra clase que necesite de sus configuracion(metodos)
public interface IClienteRepository extends CrudRepository<Cliente, Integer>{

    //a este paquete se le conoce como capa de acceso a datos

}
