package ImplementacionLista;

import java.util.ArrayList;
import java.util.List;

public class ImpListaGenerica implements interfaceLista{
	//declaracionde una liusta generica 
	protected List<Object> lista = new ArrayList<Object>();

	@Override
	public void create(Object object) {
		lista.add(object);
	}

	@Override
	public void read() {
		System.out.println(lista);
		
	}

	@Override
	public void update(int index, Object object) {
		lista.set(index, object);
		
	}

	@Override
	public void delete(int index) {
		lista.remove(index);
		
	}

	@Override
	public Object find(int index) {
		return lista.get(index);
		
	}

}
