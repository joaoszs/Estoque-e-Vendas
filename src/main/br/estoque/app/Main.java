package main.br.estoque.app;

import main.br.estoque.model.ItemVenda;
import main.br.estoque.model.Produto;
import main.br.estoque.model.Venda;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        testarVendaValida();
    }

    private static void testarVendaValida() {

        System.out.println("--- TESTE: VENDA VÁLIDA ---");

        Produto camiseta = new Produto(
                1,
                "Camiseta",
                new BigDecimal("55.49"),
                10,
                true
        );

        ItemVenda item = new ItemVenda(camiseta, 3);

        Venda venda = new Venda(1, LocalDate.now());

        venda.adicionarItem(item);
        venda.finalizar();

        System.out.println("Estoque esperado: 7");
        System.out.println("Estoque atual: "
                + camiseta.getQuantidadeEstoque());

        System.out.println("Total esperado: 166.47");
        System.out.println("Total atual: "
                + venda.calcularTotal());

        System.out.println("Finalizada: "
                + venda.isFinalizada());
        
        
    }
    
    private static void verificar(
    	boolean condicao, String descricao) {
	        if (condicao) {
	            System.out.println("[PASSOU] " + descricao);
	        } else {
	            System.out.println("[FALHOU] " + descricao);
	        }
    }
}