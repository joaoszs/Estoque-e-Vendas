package main.br.estoque.service;

import java.util.ArrayList;
import java.util.List;
import main.br.estoque.model.Produto;
import main.br.estoque.model.Venda;

public class Loja {
	private ArrayList<Produto> produtos; 
	private ArrayList<Venda> vendas; 
	private int proximoIdProduto;
	private int proximoIdVenda;
	
	public Loja() {
	    this.produtos = new ArrayList<>();
	    this.vendas = new ArrayList<>();
	    this.proximoIdProduto = 1;
	    this.proximoIdVenda = 1;
	}
	
	public void cadastrarProduto() {
		
	}
	
	public void buscarProdutoPorId() {
			
		}
	
	public void listarProdutos() {
		
	}
	
	public void adicionarEstoque() {
		
	}
	
	public void criarVenda() {
		
	}
	
	public void adicionarItemNaVenda(){
		
	}
	
	public void finalizarVenda() {
		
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
