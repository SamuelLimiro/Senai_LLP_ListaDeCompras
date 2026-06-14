package Senai_LLP_ListaDeCompras.src;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
     static Scanner sc = new Scanner(System.in);
    static List<ListaCompra> listas = new ArrayList<>();

    public static void main(String[] args) {

        int opcao;

        do {

            System.out.println(".-------------------.");
            System.out.println("| Gestão de compras |");
            System.out.println("'-------------------'");
            System.out.println("1. Nova lista");
            System.out.println("2. Fazer compras");
            System.out.println("3. Relatório");
            System.out.println("0. Sair");
            System.out.print(">> Opção: ");

            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {
                case 1:
                    novaLista();
                    break;
                case 2:
                    fazerCompras();
                    break;
                case 3:
                    relatorio();
                    break;
            }

        } while (opcao != 0);
    }

    private static void novaLista() {

        String sugestao = "lista_" +
                LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));

        System.out.print(">> Nova lista, informe o nome [" + sugestao + "]: ");
        String nome = sc.nextLine();

        if (nome.isBlank()) {
            nome = sugestao;
        }

        ListaCompra lista = new ListaCompra(nome);

        while (true) {

            System.out.println(">> ---Informe o item---------");
            System.out.print(">> Descrição: ");
            String descricao = sc.nextLine();

            if (descricao.isBlank()) {
                break;
            }

            System.out.print(">> Unidade (UN, KG, LT, CX): ");
            String unidade = sc.nextLine().toUpperCase();

            System.out.print(">> Quantidade: ");
            double quantidade = Double.parseDouble(sc.nextLine());

            lista.adicionarItem(
                    new ItemLista(descricao, unidade, quantidade));
        }

        listas.add(lista);

        System.out.println(">> ---Lista salva!---------");
    }

    private static void fazerCompras() {

        ListaCompra lista = selecionarLista();

        if (lista == null)
            return;

        double totalCompra = 0;

        System.out.println("\n>> ---Fazer compras [" + lista.getNome() + "]---");

        for (int i = 0; i < lista.getItens().size(); i++) {

            ItemLista item = lista.getItens().get(i);

            System.out.println("\n>> (" + (i + 1) + "/" +
                    lista.getItens().size() + ") Produto "
                    + item.getDescricao() + " "
                    + item.getQuantidade() + " "
                    + item.getUnidade());

            System.out.print(">> Quantidade [" +
                    item.getQuantidade() + " "
                    + item.getUnidade() + "]: ");

            String qtdTexto = sc.nextLine();

            double qtdCompra = qtdTexto.isBlank()
                    ? item.getQuantidade()
                    : Double.parseDouble(qtdTexto);

            System.out.print(">> Preço: ");
            double preco = Double.parseDouble(sc.nextLine());

            if (preco == 0) {
                continue;
            }

            CompraItem compra =
                    new CompraItem(item, preco, qtdCompra);

            lista.adicionarCompra(compra);

            totalCompra += compra.getTotal();

            System.out.printf("Total Item: R$ %.2f%n",
                    compra.getTotal());
        }

        System.out.println("\n>> ---Total------------------");
        System.out.printf(">> R$: %.2f%n", totalCompra);
    }

    private static void relatorio() {

        ListaCompra lista = selecionarLista();

        if (lista == null)
            return;

        System.out.println("\n>> ---Relatório [" +
                lista.getNome() + "]---");

        double total = 0;

        System.out.println(
                "Item, Descrição, Qtd, UN, Preço, Total");

        int contador = 1;

        for (CompraItem compra : lista.getCompras()) {

            System.out.printf(
                    "%d, %s, %.2f, %s, %.2f, %.2f%n",
                    contador++,
                    compra.getItem().getDescricao(),
                    compra.getQuantidadeComprada(),
                    compra.getItem().getUnidade(),
                    compra.getPrecoUnitario(),
                    compra.getTotal());

            total += compra.getTotal();
        }

        System.out.println("-----------------------------------");
        System.out.printf("TOTAL: R$ %.2f%n", total);
    }

    private static ListaCompra selecionarLista() {

        if (listas.isEmpty()) {
            System.out.println("Nenhuma lista cadastrada.");
            return null;
        }

        System.out.println("\nListas:");

        for (int i = 0; i < listas.size(); i++) {
            System.out.println((i + 1) + " - "
                    + listas.get(i).getNome());
        }

        System.out.print("Escolha: ");
        int opcao = Integer.parseInt(sc.nextLine());

        return listas.get(opcao - 1);
    }
}
