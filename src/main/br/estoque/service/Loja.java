package main.br.estoque.service;

import java.util.ArrayList;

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
	
	public ArrayList<Produto> getProdutos() {
		return produtos;
	}
	
	public ArrayList<Venda> getVendas() {
		return vendas;
	}
	
	public int getProximoIdProduto() {
		return proximoIdProduto;
	}
	
	public int getProximoIdVenda() {
		return proximoIdVenda;
	} 
}
