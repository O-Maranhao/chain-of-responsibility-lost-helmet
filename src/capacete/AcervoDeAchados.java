package capacete;

import java.util.ArrayList;
import java.util.List;

/**
Guarda os objetos achados por um setor. Cada setor tem o seu próprio acervo.
A busca ignora maiúsculas, minúsculas e espaços nas pontas.
A cada consulta o acervo anota o nome do setor no percurso, para o Main mostrar por onde o pedido passou.
*/
public class AcervoDeAchados {
    private final String nome;
    private final List<String> percurso;
    private final List<String> itens = new ArrayList<>();

    public AcervoDeAchados(String nome, List<String> percurso) {
        this.nome = nome;
        this.percurso = percurso;
    }

    public void guardar(String descricao) {
        itens.add(descricao.trim());
    }

    public boolean contem(String descricao) {
        percurso.add(nome);
        for (String item : itens) {
            if (item.equalsIgnoreCase(descricao.trim())) {
                return true;
            }
        }
        return false;
    }

    public List<String> listar() {
        return itens;
    }
}
