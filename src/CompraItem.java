package Senai_LLP_ListaDeCompras.src;

public class CompraItem {
    private ItemLista item;
    private double precoUnitario;
    private double quantidadeComprada;

    public CompraItem(ItemLista item, double precoUnitario, double quantidadeComprada) {
        this.item = item;
        this.precoUnitario = precoUnitario;
        this.quantidadeComprada = quantidadeComprada;
    }

    public ItemLista getItem() {
        return item;
    }

    public double getPrecoUnitario() {
        return precoUnitario;
    }

    public double getQuantidadeComprada() {
        return quantidadeComprada;
    }

    public double getTotal() {
        return precoUnitario * quantidadeComprada;
    }
}
