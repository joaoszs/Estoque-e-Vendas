package main.br.estoque.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import main.br.estoque.model.Produto;
import main.br.estoque.model.Venda;
import main.br.estoque.model.ItemVenda;

public class Loja {
	private ArrayList<Produto> produtos; 
	private ArrayList<Venda> vendas; 
	private int proximoIdProduto;
	private int proximoIdVenda;
	private int idVenda;
	
	public Loja() {
	    this.produtos = new ArrayList<>();
	    this.vendas = new ArrayList<>();
	    this.proximoIdProduto = 1;
	    this.proximoIdVenda = 1;
	}
	
	public void cadastrarProduto(String nome, BigDecimal preco, int quantidade) {
		
		Produto.validar(nome == null || nome.isBlank(),"O nome do produto deve ser informado.");
	    Produto.validar(preco == null || preco.signum() <= 0,"O preço deve ser maior que zero.");
	    Produto.validar(quantidade <= 0,"A quantidade deve ser maior que zero.");
	
	    for (Produto produto : produtos) {
	        if (produto.getNome().trim().equalsIgnoreCase(nome.trim())) {
	            if (produto.getPreco().compareTo(preco) != 0) {
	                System.out.println(
	                    "Preço diferente. O preço original será mantido.");
	            }
	            produto.adicionarEstoque(quantidade);
	            return;
	        }
	    }
	    
	    Produto novoProduto = new Produto(
	            proximoIdProduto,
	            nome.trim(),
	            preco,
	            quantidade,
	            true
	    );
	    
	    produtos.add(novoProduto);
	    proximoIdProduto++;
	}
	
	public Produto buscarProdutoPorId(int id) {
		
			Produto.validar(id <=0 , "O id deve ser maior que zero (0)");
			
			for (Produto produto : produtos) {
				if (produto.getId() == id) {
					return produto;
				}
			}
			
			throw new IllegalArgumentException("Produto nao encontrado com o ID: " + id);
		}
	
	public void listarProdutos() {
		
		if (produtos.isEmpty()) {
			System.out.println("Nenhum produto cadastrado.");
			return; 
		}
		
		for (Produto produto : produtos) {
			System.out.println("ID: "+ produto.getId());
			produto.exibirInformacoes();
			System.out.println("--------");
		}
	}
	
	public void adicionarEstoque(int id, int quantidade) {
		
		Produto produto = buscarProdutoPorId(id);

	    produto.adicionarEstoque(quantidade);
	}
	
	public Venda criarVenda() {
		
		Venda novaVenda = new Venda(
	            proximoIdVenda,
	            LocalDate.now()
	    );
		
		vendas.add(novaVenda);
	    proximoIdVenda++;
	    
	    return novaVenda;
	}
	
	public Venda buscarVendaPorId(int id) {

	    Produto.validar(id <= 0, "O ID deve ser maior que zero.");

	    for (Venda venda : vendas) {
	        if (venda.getId() == id) {
	            return venda;
	        }
	    }
	    
	    throw new IllegalArgumentException(
	            "Venda não encontrada com o ID: " + id
	    );
	}
	
	public void adicionarItemNaVenda(int IdVenda, int idProduto, int quantidade){
		
		Venda venda = buscarVendaPorId(IdVenda);
	    Produto produto = buscarProdutoPorId(idProduto);
	    ItemVenda item = new ItemVenda(produto, quantidade);

	    venda.adicionarItem(item);
	}
	
	public void finalizarVenda(int IdVenda) {
		
		Venda venda = buscarVendaPorId(idVenda);

	    venda.finalizar();
	}
	
	public List<Produto> getProdutos() {
	    return List.copyOf(produtos);
	}

	public List<Venda> getVendas() {
	    return List.copyOf(vendas);
	}
	
	public int getProximoIdProduto() {
		return proximoIdProduto;
	}
	
	public int getProximoIdVenda() {
		return proximoIdVenda;
	} 
}
