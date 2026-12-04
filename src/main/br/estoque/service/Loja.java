package main.br.estoque.service;

import java.util.ArrayList;

import main.br.estoque.model.Produto;
import main.br.estoque.model.Venda;

public class Loja {
	private ArrayList<Produto> produtos; 
	private ArrayList<Venda> vendas; 
	private int proximoIdProduto;
	private int proximoIdVenda; 
}
