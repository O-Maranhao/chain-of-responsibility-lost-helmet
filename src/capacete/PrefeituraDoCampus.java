package capacete;

/**
Elo concreto (ConcreteHandler). Procura o item na Prefeitura do Campus e, se não
encontrar, repassa o pedido ao próximo elo.
*/
public class PrefeituraDoCampus extends Handler {
    private final AcervoDeAchados acervo;

    public PrefeituraDoCampus(AcervoDeAchados acervo) {
        this.acervo = acervo;
    }

    @Override
    public void analisar(Pedido pedido) {
        if (localizouCapacete(pedido)) {
            pedido.atualizarStatus("Capacete localizado na Prefeitura do Campus");
        } else if (proximo != null) {
            proximo.analisar(pedido);
        }
    }

    private boolean localizouCapacete(Pedido pedido) {
        return acervo.contem(pedido.obterDescricao());
    }
}
