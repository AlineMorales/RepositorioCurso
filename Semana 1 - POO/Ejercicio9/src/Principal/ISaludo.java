package Principal;
@FunctionalInterface //este es un marcador especial que indica que esta es una interface funcional
//INterface funcional: Es una interface con un solo metodo, y se usan para las expresiones lambda

public interface ISaludo {
	//al utilizar el mercado, la interfce esta oblida a tener ese unico metodo
	public String saludar(String saludo, String despedida);

}
