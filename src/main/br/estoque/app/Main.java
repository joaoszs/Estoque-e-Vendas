package main.br.estoque.app;

import main.br.estoque.model.ItemVenda;
import main.br.estoque.model.Produto;
import main.br.estoque.model.Venda;
import main.br.estoque.service.Loja;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
    	
    	testarCriacaoVenda();

        testarBuscarVendaPorId();

        testarAdicionarItemNaVenda();

        testarFinalizarVenda();

        testarFinalizarVendaVazia();

        testarAlterarVendaFinalizada();
    	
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
    
    private static void testarEstoqueInsuficiente() {

        System.out.println("=== TESTE: ESTOQUE INSUFICIENTE ===");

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

        Venda venda = new Venda(1, LocalDate.now());
        venda.adicionarItem(new ItemVenda(camiseta, 3));
        venda.adicionarItem(new ItemVenda(calca, 8));

        try {
            venda.finalizar();
            verificar(false, "Deveria lançar uma exceção");
        } catch (IllegalStateException e) {
            verificar(true, "Exceção lançada corretamente");
            System.out.println(e.getMessage());
        }
        verificar(
                camiseta.getQuantidadeEstoque() == 10,
                "Estoque da camiseta preservado"
        );
        verificar(
                calca.getQuantidadeEstoque() == 5,
                "Estoque da calça preservado"
        );
        verificar(
                !venda.isFinalizada(),
                "Venda permanece aberta"
        );
    }
    
    private static void testarProdutosRepetidos() {

        System.out.println("=== TESTE: PRODUTOS REPETIDOS ===");

        Produto camiseta = new Produto(
                1,
                "Camiseta",
                new BigDecimal("55.49"),
                10,
                true
        );

        Venda venda = new Venda(1, LocalDate.now());
        venda.adicionarItem(new ItemVenda(camiseta, 6));
        venda.adicionarItem(new ItemVenda(camiseta, 7));

        try {
            venda.finalizar();
            verificar(false, "Venda deveria ser recusada");

        } catch (IllegalStateException e) {
            verificar(true, "Estoque insuficiente identificado");
        }

        verificar(
                camiseta.getQuantidadeEstoque() == 10,
                "Estoque original preservado"
        );

        verificar(
                !venda.isFinalizada(),
                "Venda não finalizada"
        );
    }
    
    private static void testarCadastroInvalido() {

        Loja loja = new Loja();

        try {
            loja.cadastrarProduto("Camiseta", new BigDecimal("-55.49"), 10);

            System.out.println("FALHOU: deveria lançar uma exceção.");

        } catch (IllegalArgumentException e) {
            System.out.println("Exceção capturada: " + e.getMessage());
        }

        System.out.println("Quantidade de produtos: " + loja.getProdutos().size());
        System.out.println("Próximo ID: " + loja.getProximoIdProduto());
    }
    
    private static void testarCriacaoVenda() {

        System.out.println("=== TESTE: CRIAR VENDA ===");

        Loja loja = new Loja();

        Venda venda1 = loja.criarVenda();
        Venda venda2 = loja.criarVenda();

        verificar(venda1.getId() == 1,
                "ID da primeira venda");

        verificar(venda2.getId() == 2,
                "ID da segunda venda");

        verificar(loja.getVendas().size() == 2,
                "Quantidade de vendas cadastradas");

        verificar(!venda1.isFinalizada(),
                "Venda criada com status aberto");

        verificar(venda1.getItens().isEmpty(),
                "Venda criada sem itens");

        verificar(loja.getProximoIdVenda() == 3,
                "Próximo ID atualizado");
    }
    
    private static void testarBuscarVendaPorId() {

        System.out.println("=== TESTE: BUSCAR VENDA ===");

        Loja loja = new Loja();

        loja.criarVenda();
        loja.criarVenda();

        Venda venda = loja.buscarVendaPorId(2);

        verificar(venda.getId() == 2,
                "Venda encontrada corretamente");

        try {

            loja.buscarVendaPorId(999);

            verificar(false, "Deveria lançar uma exceção");

        } catch (IllegalArgumentException e) {

            verificar(true, "Venda inexistente identificada");
        }
    }
    
    private static void testarAdicionarItemNaVenda() {

        System.out.println("=== TESTE: ADICIONAR ITEM ===");

        Loja loja = new Loja();

        loja.cadastrarProduto(
                "Camiseta",
                new BigDecimal("55.49"),
                10
        );

        Venda venda = loja.criarVenda();

        loja.adicionarItemNaVenda(venda.getId(), 1, 3);

        verificar(venda.getItens().size() == 1,
                "Item adicionado à venda");

        verificar(venda.getItens().get(0).getQuantidade() == 3,
                "Quantidade correta");

        verificar(venda.calcularTotal()
                .compareTo(new BigDecimal("166.47")) == 0,
                "Valor total correto");

        verificar(loja.buscarProdutoPorId(1)
                .getQuantidadeEstoque() == 10,
                "Estoque preservado antes da finalização");
    }
    
    private static void testarFinalizarVenda() {

        System.out.println("=== TESTE: FINALIZAR VENDA ===");

        Loja loja = new Loja();

        loja.cadastrarProduto(
                "Camiseta",
                new BigDecimal("55.49"),
                10
        );

        Venda venda = loja.criarVenda();

        loja.adicionarItemNaVenda(venda.getId(), 1, 3);

        loja.finalizarVenda(venda.getId());

        Produto produto = loja.buscarProdutoPorId(1);

        verificar(venda.isFinalizada(),
                "Venda finalizada com sucesso");

        verificar(produto.getQuantidadeEstoque() == 7,
                "Estoque atualizado corretamente");

        verificar(venda.calcularTotal()
                .compareTo(new BigDecimal("166.47")) == 0,
                "Total da venda correto");
    }
    
    private static void testarFinalizarVendaVazia() {

        System.out.println("=== TESTE: VENDA VAZIA ===");

        Loja loja = new Loja();

        Venda venda = loja.criarVenda();

        try {

            loja.finalizarVenda(venda.getId());

            verificar(false, "Venda vazia não deveria finalizar");

        } catch (IllegalStateException e) {

            verificar(true, "Venda vazia recusada corretamente");
        }

        verificar(!venda.isFinalizada(),
                "Venda permanece aberta");
    }
    
    private static void testarAlterarVendaFinalizada() {

        System.out.println("=== TESTE: ALTERAR VENDA FINALIZADA ===");

        Loja loja = new Loja();

        loja.cadastrarProduto(
                "Camiseta",
                new BigDecimal("55.49"),
                10
        );

        Venda venda = loja.criarVenda();

        loja.adicionarItemNaVenda(venda.getId(), 1, 3);

        loja.finalizarVenda(venda.getId());

        try {

            loja.adicionarItemNaVenda(venda.getId(), 1, 2);

            verificar(false, "Venda não deveria aceitar novos itens");

        } catch (IllegalStateException e) {

            verificar(true, "Alteração bloqueada corretamente");
        }

        verificar(venda.getItens().size() == 1,
                "Itens originais preservados");
    }
    
}