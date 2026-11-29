package main.br.estoque.app;

import main.br.estoque.model.Produto;
import java.math.BigDecimal;

public class Main {
	public static void main(String[] args) {
		
		Produto camiseta = new Produto(
				1, 
				"camisa",
				new BigDecimal("55.49"),
				5,
				true);
		
		System.out.println("");
		camiseta.exibirInformacoes();
		System.out.println("");
		camiseta.adicionarEstoque(5);
		System.out.println("");
		camiseta.exibirInformacoes();
		System.out.println("");
		camiseta.retirarEstoque(10);
		System.out.println("");
		camiseta.exibirInformacoes();
	}
}
