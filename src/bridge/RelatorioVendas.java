package bridge;

import java.util.List;

public class RelatorioVendas extends Relatorio {

    public RelatorioVendas(Exportador exportador) {
        super(exportador);
    }

    @Override
    public void gerar() {
        exportador.exportar("Relatório de Vendas", itens, calcularTotal());
    }

    @Override
    public void gerar(boolean detalhado) {
        List<ItemRelatorio> itensFiltrados = filtrarItensDetalhados(detalhado);
        double total = calcularTotalFiltrado(itensFiltrados);
        exportador.exportar("Relatório de Vendas", itensFiltrados, total);
    }
}