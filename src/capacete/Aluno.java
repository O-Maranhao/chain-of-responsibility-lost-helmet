package capacete;

/**
Cliente do padrão (Client). Quem perdeu o capacete e pede ajuda.
Só conhece o primeiro elo da corrente e não sabe qual setor vai resolver o pedido.
*/
public class Aluno {
    private final String nome;
    private final Handler primeiroElo;

    public Aluno(String nome, Handler primeiroElo) {
        this.nome = nome;
        this.primeiroElo = primeiroElo;
    }

    public void solicitarAjuda(Pedido pedido) {
        primeiroElo.analisar(pedido);
    }
}
