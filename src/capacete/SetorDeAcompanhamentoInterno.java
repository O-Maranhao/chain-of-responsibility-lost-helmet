package capacete;

/**
Último elo da corrente (ConcreteHandler). Se também não encontrar o item, encerra o
pedido como não localizado, pois não há próximo elo.
*/
public class SetorDeAcompanhamentoInterno extends Handler {
    private final AcervoDeAchados acervo;

    public SetorDeAcompanhamentoInterno(AcervoDeAchados acervo) {
        this.acervo = acervo;
    }

    @Override
    public void analisar(Pedido pedido) {
        if (localizouCapacete(pedido)) {
            pedido.atualizarStatus("Capacete localizado pelo Setor de Acompanhamento Interno");
        } else {
            pedido.atualizarStatus("Capacete não localizado");
        }
    }

    private boolean localizouCapacete(Pedido pedido) {
        return acervo.contem(pedido.obterDescricao());
    }
}
