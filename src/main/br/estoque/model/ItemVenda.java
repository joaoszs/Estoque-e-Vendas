package main.br.estoque.model;

import java.math.BigDecimal;

public class ItemVenda {
	Produto produto;
	private int quantidade;
	BigDecimal precoUnitario;
	
	public ItemVenda (Produto produto, int quantidade, BigDecimal precoUnitario) {
		this.produto = produto;
		this.quantidade = quantidade;
		this.precoUnitario = precoUnitario;
	}
	
	public void calcularSubtotal(){
		
	}
	
	public Produto getProduto() {
		return produto;
	}
	public void setProduto(Produto produto) {
		this.produto = produto;
	}
	public int getQuantidade() {
		return quantidade;
	}
	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}
	public BigDecimal getPrecoUnitario() {
		return precoUnitario;
	}
	public void setPrecoUnitario(BigDecimal precoUnitario) {
		this.precoUnitario = precoUnitario;
	}
}
