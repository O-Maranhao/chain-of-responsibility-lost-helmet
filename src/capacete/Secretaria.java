package capacete;

/**
Primeiro elo da corrente (ConcreteHandler). Procura o item na Secretaria e, se não
encontrar, repassa o pedido ao próximo elo.
*/
public class Secretaria extends Handler {
    private final AcervoDeAchados acervo;

    public Secretaria(AcervoDeAchados acervo) {
        this.acervo = acervo;
    }

    @Override
    public void analisar(Pedido pedido) {
        if (localizouCapacete(pedido)) {
            pedido.atualizarStatus("Capacete localizado na Secretaria");
        } else if (proximo != null) {
            proximo.analisar(pedido);
        }
    }

    private boolean localizouCapacete(Pedido pedido) {
        return acervo.contem(pedido.obterDescricao());
    }
}
