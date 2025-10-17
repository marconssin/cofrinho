package uninter;

public class Euro extends Moeda {

	double valor_convertido = 0.0;
	@Override
	String info() {
		return "Euro";
	}

	@Override
	double converter() {
		valor_convertido = valor * 7;
		return valor_convertido;
	}
}
