package Senai_LLP_ListaDeCompras.src;

import java.util.ArrayList;
import java.util.List;

public class ListaCompra {
     private String nome;
    private List<ItemLista> itens;
    private List<CompraItem> compras;

    public ListaCompra(String nome) {
        this.nome = nome;
        this.itens = new ArrayList<>();
        this.compras = new ArrayList<>();
    }

    public String getNome() {
        return nome;
    }

    public List<ItemLista> getItens() {
        return itens;
    }

    public List<CompraItem> getCompras() {
        return compras;
    }

    public void adicionarItem(ItemLista item) {
        itens.add(item);
    }

    public void adicionarCompra(CompraItem compra) {
        compras.add(compra);
    }
}
