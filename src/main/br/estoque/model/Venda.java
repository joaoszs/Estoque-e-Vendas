package main.br.estoque.model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Venda {
	private int id;
	private LocalDate data;
	private ArrayList<ItemVenda> itens;
	private boolean finalizada;
}
