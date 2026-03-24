package EstaticosYConstantes;

public class Prueba {

	public static void main(String[] args) {
		
		//Instranciar Principal
		Principal obj = new Principal();
		
		//acceder a los miembros 
		System.out.println("Valor de una variable mediante instanacia " + obj.frase2);
		System.out.println("Valor de una variable a traves de una clase " + Principal.frase1);
		
	}

}
