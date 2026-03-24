package Principal;

import java.util.ArrayList;
import java.util.List;

import Entidad.Alumno;

public class Principal {

	public static void main(String[] args) {
		List<Alumno> lista = new ArrayList<Alumno>();

		// agregar alumnos a las lista
		lista.add(new Alumno(854217, "Mario", "Jimenez", "Gonzales", 21, "Lic.Mediciona", "Buap"));
		lista.add(new Alumno(102345, "Ana", "Lopez", "Ramirez", 22, "Ing. Sistemas", "UNAM"));
		lista.add(new Alumno(298765, "Carlos", "Hernandez", "Torres", 20, "Lic. Derecho", "IPN"));
		lista.add(new Alumno(334455, "Sofia", "Martinez", "Vazquez", 23, "Arquitectura", "Tec de Monterrey"));
		lista.add(new Alumno(556677, "Luis", "Garcia", "Perez", 19, "Lic. Psicologia", "UANL"));
		lista.add(new Alumno(778899, "Elena", "Rodriguez", "Soto", 21, "Lic. Administración", "IBERO"));
		lista.add(new Alumno(112233, "Jorge", "Ruiz", "Castillo", 24, "Ing. Industrial", "BUAP"));
		lista.add(new Alumno(998877, "Daniela", "Morales", "Flores", 20, "Lic. Nutricion", "UDLAP"));

		/*
		 * sintaxis de una expresiones lambda(funciones de flecha) (arg1) -> {cuerpo}
		 * (tipo1, tipo1, arg1) -> {cuerpo}
		 */

		// Imprimir los nombres de los alumnos
		lista.forEach((alu) -> {
			System.out.println("Nombre del alumno: "  + alu.getNombre() + " " + alu.getaPaterno());
		});
		// imprimir el detalle de los alumnos con filtros(solo los alumnos de una
		// universidad)

		/* Streams son como una tuberia agua , el agua fluye por la tuberia y se tranforma
		 * Streams: "flujo de datos"
		 * 3 partes principales:
		 * 1. Fuente: de donde vienen los datos(lista, array, etc)
		 * 2. Operaciones: Lo que hacemos con los datos(filtrarlos, tranfromalos)
		 * 3. Terminal: El resultado final(cuando mandamos a imprimir el resultado)
		 */
		System.out.println("---------Detalle de alumno---------");
		lista.stream().filter(alu -> alu.getUniversidad().equalsIgnoreCase("buap"))
				.forEach(alumno -> System.out.println("Nombre: " + alumno.getNombre() + " " + alumno.getaPaterno()
						+ " estudia " + alumno.getCarrera() + " en la universidad " + alumno.getUniversidad()));
		
		//expresion lambda con interfaces funcionales
		ISaludo mensaje = (saludo, despedida) -> saludo + " y " + despedida;
		
		System.out.println(mensaje.saludar("Hola con expresiones Lambda", "Hasta luego!"));
	}

}
