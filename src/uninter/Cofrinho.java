package uninter;

import java.util.ArrayList;

public class Cofrinho {

	private ArrayList<Moeda> listaMoedas = new ArrayList<Moeda>();
	double valor_convertido = 0.0;
	
	public void adicionar(Moeda m) {
		listaMoedas.add(m);
	}
	
	public void remover(Moeda m) {
		int i = 0;
		int indice_removido = 99;
		for (Moeda mo : listaMoedas) {
			if (mo.valor == m.valor & mo.info() == m.info()) { 
				indice_removido = i;
			}
			i++;
		}
		if (indice_removido != 99) {
			listaMoedas.remove(indice_removido);
		}else {
			System.out.println("Moeda não encontrada!");
		}
	}
	
	public void listagemMoedas() {
		System.out.println("Moedas no cofrinho: ");
		for (Moeda mo : listaMoedas) {
			System.out.printf("Moeda: %s - Valor: %.2f\n", mo.info(),mo.valor);
		}
	}

	public void totalConvertido() {
		valor_convertido = 0.0;
		for (Moeda mo : listaMoedas) {
			valor_convertido = valor_convertido + mo.converter();
		}
		System.out.printf("Valor das Moedas Convertido para Real: %.2f\n",valor_convertido);
	}
}

