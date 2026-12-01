package main.br.estoque.model;

import java.lang.reflect.Array;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

public class Venda {
	private Produto produto; 
	private int id;
	private LocalDate data;
	private ArrayList<ItemVenda> itens;
	private boolean finalizada;
	
	public Venda (int id, LocalDate data, ArrayList<ItemVenda> itens, boolean finalizada, Produto produto) {
		
		this.id = id;
		this.data = data;
		this.itens = new ArrayList<ItemVenda>();
		this.finalizada = false;
		this.produto = produto;
	}
	 
	public void adicionarItem(ItemVenda item) {
		
		if (finalizada) {
	        throw new IllegalStateException(
	                "A venda já foi finalizada.");
	    }
		
	    if (item == null) {
	        throw new IllegalArgumentException(
	                "O item não pode ser nulo.");
	    }
		
		itens.add(item);
	}
	
	public BigDecimal calcularTotal() {
		BigDecimal total = BigDecimal.ZERO;
		
		for (ItemVenda item : itens) {
			total = total.add(item.calcularSubtotal());
		}
		
		return total; 	
		}
	
	public void finalizar() {
		
		if (finalizada) {
	        throw new IllegalStateException(
	                "A venda já foi finalizada.");
	    }

	    if (itens.isEmpty()) {
	        throw new IllegalStateException(
	                "A venda não possui itens.");
	    }
		
		for (ItemVenda item : itens) {
			Produto produto = item.getProduto();
			int quantidade = item.getQuantidade();
			produto.retirarEstoque(quantidade);
		}
		
		this.finalizada = true;
	}
	
	public void exibirResumo() {
		
		for (ItemVenda item : itens) {

	        System.out.println("Produto: "+ item.getProduto().getNome());
	        System.out.println("Quantidade: "+ item.getQuantidade());
	        System.out.println("Preço unitário: "+ item.getPrecoUnitario());
	        System.out.println("Subtotal: "+ item.calcularSubtotal());
	        System.out.println("------------------------");
	    }
			System.out.println("Total: " + calcularTotal());
			System.out.println("Finalizada: " + finalizada);
	}
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public LocalDate getData() {
		return data;
	}
	public void setData(LocalDate data) {
		this.data = data;
	}
	public ArrayList<ItemVenda> getItens() {
		return itens;
	}
	public void setItens(ArrayList<ItemVenda> itens) {
		this.itens = itens;
	}
	public boolean isFinalizada() {
		return finalizada;
	}
	public void setFinalizada(boolean finalizada) {
		this.finalizada = finalizada;
	}
}

