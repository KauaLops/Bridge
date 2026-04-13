package bridge;

import java.util.ArrayList;
import java.util.List;

public abstract class Relatorio {
    protected Exportador exportador;
    protected List<ItemRelatorio> itens;

    public Relatorio(Exportador exportador) {
        this.exportador = exportador;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(ItemRelatorio item) {
        itens.add(item);
    }

    protected double calcularTotal() {
        double total = 0;
        for (ItemRelatorio item : itens) {
            total += item.getValor();
        }
        return total;
    }

    protected List<ItemRelatorio> filtrarItensDetalhados(boolean detalhado) {
        List<ItemRelatorio> filtrados = new ArrayList<>();

        for (ItemRelatorio item : itens) {
            if (detalhado) {
                filtrados.add(item);
            } else {
                if (item.getValor() >= 100) {
                    filtrados.add(item);
                }
            }
        }

        return filtrados;
    }

    protected double calcularTotalFiltrado(List<ItemRelatorio> itensFiltrados) {
        double total = 0;
        for (ItemRelatorio item : itensFiltrados) {
            total += item.getValor();
        }
        return total;
    }

    public abstract void gerar();

    public abstract void gerar(boolean detalhado);
}