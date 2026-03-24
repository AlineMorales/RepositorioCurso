package com.mx.ClaseAbstracta;

public class Principal {
	public static void main(String[] args) {
	
	//intancia de medico
	Medico medico = new Medico("Jose", "Huerta", 29, 521427447, "UNAM", 5, "Medico Familiar", "colita de rana", 700);
	System.out.println(medico);
	medico.trabajar();
	medico.cobrar(medico.getEspecialidad(), medico.getCostoConsulta());
	
	//instaciar abogado
	Abogado abogado = new Abogado("Juan", "Morales", 26, 754238331, "Buap", 6, "Abogado litigante", "Bufete hrmernos Morales", 1500);
	System.out.println(abogado);
	abogado.trabajar();
	abogado.cobrar(abogado.getTipo(), abogado.getHonorarios());
	}
}
