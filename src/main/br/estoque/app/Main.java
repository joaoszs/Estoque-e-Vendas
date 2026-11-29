package main.br.estoque.app;

import main.br.estoque.model.Produto;
import java.math.BigDecimal;

public class Main {
	public static void main(String[] args) {
		
		Produto Camiseta = new Produto(
				1, 
				"camisa",
				new BigDecimal("55.49"),
				5);
		
		System.out.println("");
		Camiseta.exibirInformacoes();
		System.out.println("");
		Camiseta.adicionarEstoque(5);
		System.out.println("");
		Camiseta.exibirInformacoes();
		System.out.println("");
		Camiseta.retirarEstoque(3);
		System.out.println("");
		Camiseta.exibirInformacoes();
	}
}
