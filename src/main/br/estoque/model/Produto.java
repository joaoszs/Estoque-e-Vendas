package main.br.estoque.model;

import java.math.BigDecimal;

public class Produto {
	
	private int id;
	private String nome;
	private BigDecimal preco;
	private int quantidadeEstoque;
	
	public void Produto(int id, String nome, BigDecimal preco, int quantidadeEstoque) {
		this.id = id;
		this.nome = nome;
		this.preco = preco;
		this.quantidadeEstoque = quantidadeEstoque;
	}
	
	public void adicionarEstoque(int quantidade){
		if (quantidade > 0) {
			quantidadeEstoque += quantidade;
		} else {
			throw new IllegalArgumentException ("Quantidade invalida, verifique a quantidade digitada");
		}
	}
	
	public void retirarEstoque(){
			
		}
	
	public void exibirInformacoes(){
		
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public BigDecimal getPreco() {
		return preco;
	}
	public void setPreco(BigDecimal preco) {
		this.preco = preco;
	}
	public int getQuantidadeEstoque() {
		return quantidadeEstoque;
	}
	public void setQuantidadeEstoque(int quantidadeEstoque) {
		this.quantidadeEstoque = quantidadeEstoque;
	}
	public boolean isAtivo() {
		return ativo;
	}
	public void setAtivo(boolean ativo) {
		this.ativo = ativo;
	}
	private boolean ativo; 
	
}
