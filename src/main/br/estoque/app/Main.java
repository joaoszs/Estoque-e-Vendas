package main.br.estoque.app;

import main.br.estoque.model.Produto;
import java.math.BigDecimal;

public class Main {
	public static void main(String[] args) {
		
		Produto camiseta = new Produto(
				1, 
				"Camiseta nike",
				new BigDecimal("155.99"),
				-1,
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
