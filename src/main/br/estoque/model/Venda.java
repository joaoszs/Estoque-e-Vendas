package main.br.estoque.model;

import java.util.List;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;

		public class Venda {
			private int id;
			private LocalDate data;
			private ArrayList<ItemVenda> itens;
			private boolean finalizada;
			
			public Venda(int id, LocalDate data) {
		
				if (id <= 0) {
			        throw new IllegalArgumentException(
			                "O ID da venda deve ser maior que zero.");
			    }
		
			    if (data == null) {
			        throw new IllegalArgumentException(
			                "A data da venda não pode ser nula.");
			    }
		
			    if (data.isAfter(LocalDate.now())) {
			        throw new IllegalArgumentException(
			                "A data da venda não pode ser futura.");
			    }
				
			    this.id = id;
			    this.data = data;
			    this.itens = new ArrayList<>();
			    this.finalizada = false;
			}
	 
		public List<ItemVenda> getItens() {
		    return List.copyOf(itens);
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
		        
		        int quantidadeTotal = 0;
	
		        for (ItemVenda outroItem : itens) {
		            if (outroItem.getProduto() == produto) {
		                quantidadeTotal += outroItem.getQuantidade();
		            }
		        }
		        
		        if (quantidadeTotal > produto.getQuantidadeEstoque()) {
		            throw new IllegalStateException(
		                    "Estoque insuficiente para " + produto.getNome());
		        }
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
		
		public LocalDate getData() {
			return data;
		}
		
		public ArrayList<ItemVenda> getItens1() {
			return itens;
		}
		
		public boolean isFinalizada() {
			return finalizada;
		}
	}

