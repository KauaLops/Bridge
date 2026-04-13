package bridge;

import java.util.List;

public class RelatorioFinanceiro extends Relatorio {

    public RelatorioFinanceiro(Exportador exportador) {
        super(exportador);
    }

    @Override
    public void gerar() {
        exportador.exportar("Relatório Financeiro", itens, calcularTotal());
    }

    @Override
    public void gerar(boolean detalhado) {
        List<ItemRelatorio> itensFiltrados = filtrarItensDetalhados(detalhado);
        double total = calcularTotalFiltrado(itensFiltrados);
        exportador.exportar("Relatório Financeiro", itensFiltrados, total);
    }
}