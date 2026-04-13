package bridge;

public class Main {
    public static void main(String[] args) {

        ItemRelatorio item1 = new ItemRelatorio("Produto A", 50);
        ItemRelatorio item2 = new ItemRelatorio("Produto B", 200);
        ItemRelatorio item3 = new ItemRelatorio("Produto C", 150);

        // CENÁRIO 1
        System.out.println("CENÁRIO 1 - Relatório Financeiro — PDF — Simples");
        Relatorio relatorio1 = new RelatorioFinanceiro(new ExportadorPDF());
        relatorio1.adicionarItem(item1);
        relatorio1.adicionarItem(item2);
        relatorio1.adicionarItem(item3);
        relatorio1.gerar(false);

        System.out.println();

        // CENÁRIO 2
        System.out.println("CENÁRIO 2 - Relatório Financeiro — Excel — Detalhado");
        Relatorio relatorio2 = new RelatorioFinanceiro(new ExportadorExcel());
        relatorio2.adicionarItem(item1);
        relatorio2.adicionarItem(item2);
        relatorio2.adicionarItem(item3);
        relatorio2.gerar(true);

        System.out.println();

        // CENÁRIO 3
        System.out.println("CENÁRIO 3 - Relatório de Vendas — PDF — Detalhado");
        Relatorio relatorio3 = new RelatorioVendas(new ExportadorPDF());
        relatorio3.adicionarItem(item1);
        relatorio3.adicionarItem(item2);
        relatorio3.adicionarItem(item3);
        relatorio3.gerar(true);

        System.out.println();

        // CENÁRIO 4
        System.out.println("CENÁRIO 4 - Relatório de Vendas — Excel — Simples");
        Relatorio relatorio4 = new RelatorioVendas(new ExportadorExcel());
        relatorio4.adicionarItem(item1);
        relatorio4.adicionarItem(item2);
        relatorio4.adicionarItem(item3);
        relatorio4.gerar(false);
    }
}