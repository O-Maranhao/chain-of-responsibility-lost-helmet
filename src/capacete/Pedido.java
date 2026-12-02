package capacete;

/**
Solicitação que percorre a corrente. Guarda a descrição do item perdido e o status do pedido.
*/
public class Pedido {
    private final String descricao;
    private String status = "Em análise";

    public Pedido(String descricao) {
        this.descricao = descricao;
    }

    public String obterDescricao() {
        return descricao;
    }

    public void atualizarStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return status;
    }
}
