package main.br.estoque.model;

import java.math.BigDecimal;

public class Produto {
	
	private int id;
	private String nome;
	private BigDecimal preco;
	private int quantidadeEstoque;
	
	public  Produto(int id, String nome, BigDecimal preco, int quantidadeEstoque, boolean ativo) {
		
		validar(id <= 0, "O ID deve ser maior que zero.");
		validar(nome == null || nome.isBlank(), "Nome vazio ou null, verifique novamente.");
		validar(preco == null || preco.signum() <= 0, "Valor zerado, nulo ou negativo. Verifique novamente.");
		validar(quantidadeEstoque < 0, "A quantidade do estoque não pode ser negativa.");
		validar(!ativo, "O item precisa estar ativo.");
		
		this.id = id;
		this.nome = nome;
		this.preco = preco;
		this.quantidadeEstoque = quantidadeEstoque;
		this.ativo = ativo;
	}
	
	private void validar(boolean condicaoInvalida, String mensagem) {
	    if (condicaoInvalida) {
	        throw new IllegalArgumentException(mensagem);
	    }
	}
	
	public void adicionarEstoque(int quantidade){
		if (quantidade > 0) {
			quantidadeEstoque += quantidade;
			System.out.println("Adicionado " + quantidade +" quantidade com sucesso!");
		} else {
			throw new IllegalArgumentException ("Quantidade invalida, verifique a quantidade digitada");
		}
	}
	
	public void retirarEstoque(int quantidade){
			if (quantidade <= quantidadeEstoque && quantidade > 0) {
				quantidadeEstoque -= quantidade;
				System.out.println("Retirado " + quantidade + " do estoque com sucesso!");
			} else {
				throw new IllegalArgumentException ("Quantidade invalida, verifique a quantidade digitada");
			}
		}
	
	public void exibirInformacoes(){
		System.out.println("Nome do produto: " + getNome());
		System.out.println("Preco do produto: " + getPreco());
		System.out.println("Quantidade: " + getQuantidadeEstoque());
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
