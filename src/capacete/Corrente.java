package capacete;

import java.util.List;

/**
Monta a corrente: liga cada elo ao próximo, na ordem recebida, e devolve o primeiro.
O último elo fica sem próximo. Mudar a ordem não exige alterar nenhum elo.
*/
public class Corrente {

    public static Handler montar(List<Handler> elos) {
        for (int i = 0; i < elos.size() - 1; i++) {
            elos.get(i).definirProximo(elos.get(i + 1));
        }
        elos.get(elos.size() - 1).definirProximo(null);
        return elos.get(0);
    }
}
