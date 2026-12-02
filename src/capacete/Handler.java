package capacete;

/**
Elo abstrato da corrente (Handler). Guarda a referência ao próximo elo e obriga cada
elo concreto a implementar analisar: tratar o pedido ou repassá-lo.
*/
public abstract class Handler {
    protected Handler proximo;

    public void definirProximo(Handler proximo) {
        this.proximo = proximo;
    }

    public abstract void analisar(Pedido pedido);
}
