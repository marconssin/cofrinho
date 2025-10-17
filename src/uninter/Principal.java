package uninter;

import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {

		Cofrinho cofrinho = new Cofrinho();
		int tipo_moeda;
		double valor_moeda;
		
		int opcao = 99;
		try (Scanner teclado = new Scanner(System.in)) {
			while(opcao!=0) {
			
				System.out.println("COFRINHO");
				System.out.println("1-Adicionar Moeda");
				System.out.println("2-Remover Moeda");
				System.out.println("3-Listar Moedas");
				System.out.println("4-Calcular Total Convertido para Real");
				System.out.println("0-Encerrar");
				System.out.println();
				
				opcao = teclado.nextInt();
				
				switch(opcao) {
					case 0:
						System.out.println("Encerrando ...");
						return;
					case 1:
						System.out.println("Escolha a Moeda:");
						System.out.println("1 - Real:");						
						System.out.println("2 - Dolar:");
						System.out.println("3 - Euro:");
						tipo_moeda = teclado.nextInt();
						System.out.println("Digite o valor:");
						valor_moeda = teclado.nextDouble();
						switch(tipo_moeda) {	
							case 1:
								Moeda real = new Real();
								real.valor = valor_moeda;
								cofrinho.adicionar(real);	
								break;
							case 2:
								Moeda dolar = new Dolar();
								dolar.valor = valor_moeda;
								cofrinho.adicionar(dolar);	
								break;
							case 3:
								Moeda euro = new Euro();
								euro.valor = valor_moeda;
								cofrinho.adicionar(euro);	
							default:
							System.out.println("Opcao invalida!");
						}
						break;
					case 2:
						System.out.println("Escolha a Moeda:");
						System.out.println("1 - Real:");						
						System.out.println("2 - Dolar:");
						System.out.println("3 - Euro:");
						tipo_moeda = teclado.nextInt();
						System.out.println("Digite o valor:");
						valor_moeda = teclado.nextDouble();
						switch(tipo_moeda) {	
							case 1:
								Moeda real = new Real();
								real.valor = valor_moeda;
								cofrinho.remover(real);	
								break;
							case 2:
								Moeda dolar = new Dolar();
								dolar.valor = valor_moeda;
								cofrinho.remover(dolar);	
								break;
							case 3:
								Moeda euro = new Euro();
								euro.valor = valor_moeda;
								cofrinho.remover(euro);
								break;
							default:
							System.out.println("Opcao invalida!");
						}
						break;
					case 3:
						cofrinho.listagemMoedas(); 
						break;
					case 4:
						cofrinho.totalConvertido();
						break;
					default:
					System.out.println("Opcao invalida!");				
				}
			}
		}
	}
}
