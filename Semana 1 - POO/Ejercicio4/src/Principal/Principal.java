package Principal;

import Entidades.Fruta;
import Entidades.Juguete;
import Implementacion.ImplementacionFruta;
import ImplementacionLista.ImpJuguete;

public class Principal {

	public static void main(String[] args) {
		//instanciar Fruta
		Fruta f1 = new Fruta("Mango", "amarillo", 1, 20, "verano");
		Fruta f2 = new Fruta("Sandia", "verde", 1, 15, "Todo el anio");
		Fruta f3 = new Fruta("Mandarina", "naranja", 1, 25, "Otoño");
		
		//implementacion
		ImplementacionFruta impF = new ImplementacionFruta();
		
		Fruta auxF = null;
		
		//guardar
		impF.create(f1.getNombre(), f1);
		impF.create(f2.getNombre(), f2);
		impF.create(f3.getNombre(), f3);
		
		//leer
		impF.read();
		
		//buscar
		//casteo: cambio de dtaos 
		auxF = (Fruta) impF.find(f1.getNombre());
		
		System.out.println("Encontrado " +  auxF);
		
		//eliminar
		auxF = (Fruta) impF.find(f1.getNombre());
		impF.delete(auxF.getNombre());
		impF.read();
		
		//contar
		impF.count();
		
		//instancia de juguete 
		System.out.println("-----------JUGUETE-------------");
		Juguete toy = new Juguete(5236L, "Barbie", "Mattel", "Rosa", 600, "+3");
		Juguete toy1 = new Juguete(7852L, "Hot-wheels", "Hot-wheels", "Rojo", 50, "+5");
		Juguete toy2 = new Juguete(35347L, "Bloques", "Lego", "multicolor", 1500, "+10");
		
		//instaciar implementacion de juguete
		ImpJuguete impJ = new ImpJuguete();
		
		//auxiliar
		Juguete auxJ = null;
		
		//crear
		impJ.create(toy1);
		impJ.create(toy);
		impJ.create(toy2);
		
		//leer
		impJ.read();
		

	}

}
