package uninter;

public class Dolar extends Moeda {
	
	double valor_convertido = 0.0;
	@Override
	String info() {
		return "Dolar";
	}

	@Override
	double converter() {
		valor_convertido = valor * 6;
		return valor_convertido;
	}

}
