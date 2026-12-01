package main.br.estoque.app;

import main.br.estoque.model.ItemVenda;
import main.br.estoque.model.Produto;
import main.br.estoque.model.Venda;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {
	public static void main(String[] args) {
		
		Produto camiseta = new Produto(
		        1,
		        "Camiseta",
		        new BigDecimal("55.49"),
		        10,
		        true
		);

		Produto calca = new Produto(
		        2,
		        "Calça",
		        new BigDecimal("100.00"),
		        5,
		        true
		);

		ItemVenda item1 = new ItemVenda(camiseta, 3);

		ItemVenda item2 = new ItemVenda(calca, 2);

		Venda venda = new Venda(1, LocalDate.now(), null, false, calca);

		venda.adicionarItem(item1);
		venda.adicionarItem(item2);

		venda.finalizar();

		venda.exibirResumo();

		System.out.println(camiseta.getQuantidadeEstoque());
		System.out.println(calca.getQuantidadeEstoque());
		
	}
}
