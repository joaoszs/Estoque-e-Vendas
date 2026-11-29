package main.br.estoque.app;

import main.br.estoque.model.ItemVenda;
import main.br.estoque.model.Produto;
import java.math.BigDecimal;

public class Main {
	public static void main(String[] args) {
		
		Produto mouse = new Produto(
		        1,
		        "Mouse",
		        new BigDecimal("55.49"),
		        10,
		        true
		);

		ItemVenda item = new ItemVenda(mouse, 3);

		System.out.println(item.calcularSubtotal());

		mouse.setPreco(new BigDecimal("80.00"));

		System.out.println(item.calcularSubtotal());
		System.out.println(mouse.getPreco());
	}
}
