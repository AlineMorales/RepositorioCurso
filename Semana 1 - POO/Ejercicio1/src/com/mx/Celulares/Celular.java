package com.mx.Celulares;

public class Celular {
	
	/*definicion de los atributos:caracteristicas que definen al objeto
	 * generalmente se declaran en private o protected(si usaremos herencia)
	 */
	private String marca; //String es el tipo de dato, y es de tipo cadena
	private String modelo;
	private String imei;
	private String color;
	private double precio;//double es para menejar numeros con decimales
	//existent tambien int para numeros enteros, long para numeros demasiado largos
	//entre otro tipo de datos
	
	//declaracion de los metodos para definir el comportamiento del objeto 
	
	//constructoress: para inicializar la clase, se crean con el nombre de la clase y
	//los valores que puede incializar 
	
	//constructor por defecto o vacio;
	public Celular() {
		
	}
	
	//constructor parametrizado: inializa la clase con valores especificos 
	public Celular(String marca, String modelo, String imei, String color, double precio) {
		this.marca = marca; //me ayuda a definir que en la instancia del objeto, el valor
		//String que yo mande aqui, se refiere a la marca del celular
		this.modelo = modelo;
		this.imei = imei;
		this.color = color;
		this.precio = precio;
	}
	
	//declaracion de getters y setter: como generalmente los atributos se declaran en
	//private, se crean estos metodos para acceder a los atributos de manera controlada
	
	//getter: devuelve el valor del atributo
	public String getMarca() {
		return this.marca;
	}
	
	//setter: modifica el valor del atributo con validaciones 
	public void setMarca(String nuevaMarca) {
		this.marca = nuevaMarca; //el valor que yo mande como nuevaMarca, se asignara
		//como el nuevo valor del atributo
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getImei() {
		return imei;
	}

	public void setImei(String imei) {
		this.imei = imei;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}
	
	
//ToString: Es un metodo de la super clase de java que nos permite crear una cadena
	//para visualizar los valores de mi clase, o sea convertir en legible lo que yo
	//defina como objeto, vizualizar en consola el obejto legible 

	@Override
	public String toString() {
		return "Celular [marca=" + marca + ", modelo=" + modelo + ", imei=" + imei + ", color=" + color + ", precio="
				+ precio + "]\n";
	}
	
	
	
	
	
	
	
	

}
