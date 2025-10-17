package uninter;

public class Real extends Moeda {

	double valor_convertido = 0.0;
	@Override
	String info() {
		return "Real";
	}

	@Override
	double converter() {
		valor_convertido = valor;
		return valor_convertido;
	}
}
