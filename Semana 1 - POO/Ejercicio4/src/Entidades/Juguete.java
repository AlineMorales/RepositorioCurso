package Entidades;

public class Juguete {
	
	private Long sku; //clave
	private String nombre;
	private String fabricante;
	private String color;
	private double precio;
	private String edades;
	
	public Juguete() {
		
	}

	public Juguete(Long sku, String nombre, String fabricante, String color, double precio, String edades) {
		super();
		this.sku = sku;
		this.nombre = nombre;
		this.fabricante = fabricante;
		this.color = color;
		this.precio = precio;
		this.edades = edades;
	}

	public Long getSku() {
		return sku;
	}

	public void setSku(Long sku) {
		this.sku = sku;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getFabricante() {
		return fabricante;
	}

	public void setFabricante(String fabricante) {
		this.fabricante = fabricante;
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

	public String getEdades() {
		return edades;
	}

	public void setEdades(String edades) {
		this.edades = edades;
	}

	@Override
	public String toString() {
		return "Juguete [sku=" + sku + ", nombre=" + nombre + ", fabricante=" + fabricante + ", color=" + color
				+ ", precio=" + precio + ", edades=" + edades + "]";
	}
	
	

}
