package capacete;

/**
Elo concreto (ConcreteHandler). Procura o item na portaria e, se não encontrar,
repassa o pedido ao próximo elo.
*/
public class Porteiro extends Handler {
    private final AcervoDeAchados acervo;

    public Porteiro(AcervoDeAchados acervo) {
        this.acervo = acervo;
    }

    @Override
    public void analisar(Pedido pedido) {
        if (localizouCapacete(pedido)) {
            pedido.atualizarStatus("Capacete localizado pelo Porteiro");
        } else if (proximo != null) {
            proximo.analisar(pedido);
        }
    }

    private boolean localizouCapacete(Pedido pedido) {
        return acervo.contem(pedido.obterDescricao());
    }
}
