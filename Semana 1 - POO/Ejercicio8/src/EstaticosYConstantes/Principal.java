package EstaticosYConstantes;

public class Principal {
	
	//miembro Estatico: Metodos o atrbutos que se asocian a una clase en lugar de una instancias
	//mimbros constantes: son variables que durante la ejecucion no cambian 
	
	//miembro estatico:Variable asocioada a una clase
	public static String frase1 = "Miembro estatico";
	
	//Constante o variable final:No cambia despues de la incializacion
	public final String frase2 = "Variable final constante";
	
	//Constante estatica: variable final asociada una clase
	public static final String frase3 = "Variable final estatica";

	public static void main(String[] args) {
		
		//acceso a mimhbros estaticos, directamente desde mi clase 
		System.out.println(frase1);
		System.out.println(frase3); 
		
		//ejemplo, calcular el area de un circulo 
		float radio = 5;
		double area = calcularAreaCirculo(radio);
		System.out.println("El area del circulo con radio de " + radio + " es de " + area);

	}//fin del metodo main
	
	//metodo estatico asociado a mi clase 
	public static double calcularAreaCirculo(float radio) {
		return Math.PI * (radio * radio);
	}

}
