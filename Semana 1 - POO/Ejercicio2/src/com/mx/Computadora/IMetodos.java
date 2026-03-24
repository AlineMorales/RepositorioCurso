package com.mx.Computadora;

public interface IMetodos {
	
	//es una platilla que contiene un grupo de metodos abstractos que 
	//seran implementados por una o mas clases 
	
	public void create(Computadora computadora);
	public void read();
	public void update(int indice, Computadora computadora);
	public void delete(int indice);
	public Computadora find(int indice);

}
