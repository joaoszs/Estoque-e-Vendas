package main.br.estoque.model;

import java.math.BigDecimal;

public class ItemVenda {
	private Produto produto;
	private int quantidade;
	private BigDecimal precoUnitario;
	
	public ItemVenda (Produto produto, int quantidade) {
		
		Produto.validar(produto == null,"O produto deve ser informado.");
	    Produto.validar(quantidade <= 0,"A quantidade deve ser maior que zero.");
		
		this.produto = produto;
		this.quantidade = quantidade;
		this.precoUnitario = produto.getPreco();
	}
	
	public BigDecimal calcularSubtotal(){
		
		Produto.validar(quantidade < 0, "A quantidade deve ser maior que zero.");
	    return precoUnitario.multiply(BigDecimal.valueOf(quantidade));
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
