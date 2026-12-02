package capacete;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//Programa de terminal para testar a corrente. Mostra um menu e executa a opção escolhida.


public class Main {
    private static final String[] NOMES = {
        "Secretaria",
        "Prefeitura do Campus",
        "Porteiro",
        "Setor de Acompanhamento Interno"
    };

    private final Scanner teclado = new Scanner(System.in);
    private final List<String> percurso = new ArrayList<>();
    private final AcervoDeAchados[] acervos = new AcervoDeAchados[4];
    private final Handler[] setores = new Handler[4];
    private List<Integer> ordem = new ArrayList<>(List.of(0, 1, 2, 3));
    private Aluno aluno;

    public static void main(String[] args) {
        new Main().executar();
    }

    public Main() {
        for (int i = 0; i < NOMES.length; i++) {
            acervos[i] = new AcervoDeAchados(NOMES[i], percurso);
        }
        setores[0] = new Secretaria(acervos[0]);
        setores[1] = new PrefeituraDoCampus(acervos[1]);
        setores[2] = new Porteiro(acervos[2]);
        setores[3] = new SetorDeAcompanhamentoInterno(acervos[3]);
        montarCorrente();
    }

    private void executar() {
        int opcao = -1;
        while (opcao != 0) {
            mostrarMenu();
            opcao = lerNumero("Opção: ");
            System.out.println();

            if (opcao == 1) {
                perderItem();
            } else if (opcao == 2) {
                registrarAchado();
            } else if (opcao == 3) {
                listarAchados();
            } else if (opcao == 4) {
                mostrarCorrente();
            } else if (opcao == 5) {
                mudarOrdem();
            } else if (opcao != 0) {
                System.out.println("Opção inválida.");
            }
        }
        System.out.println("Encerrando.");
    }

    private void mostrarMenu(){
        System.out.println();
        System.out.println("== PERDI MEU CAPACETE B)=");
        System.out.println("1 - Perder um item e pedir ajuda");
        System.out.println("2 - Registrar item achado em um setor");
        System.out.println("3 - Ver itens guardados em cada setor");
        System.out.println("4 - Ver a ordem da corrente");
        System.out.println("5 - Mudar a ordem da corrente");
        System.out.println("0 - Sair");
    }

    private void perderItem() {
        System.out.print("O que você perdeu? (Enter para capacete): ");
        String descricao = teclado.nextLine().trim();
        if (descricao.isEmpty()) {
            descricao = "capacete";
        }

        Pedido pedido = new Pedido(descricao);
        percurso.clear();
        aluno.solicitarAjuda(pedido);

        System.out.println();
        for (int i = 0; i < percurso.size(); i++) {
            if (i < percurso.size() - 1) {
                System.out.println(percurso.get(i) + ": não achou, passando para o próximo.");
            } else {
                System.out.println(percurso.get(i) + ": " + pedido);
            }
        }
        System.out.println("Setores consultados: " + percurso.size() + " de " + NOMES.length);
    }

    private void registrarAchado() {
        int setor = escolherSetor();
        if (setor == -1) {
            return;
        }
        System.out.print("Qual item foi achado? (Enter para capacete): ");
        String item = teclado.nextLine().trim();
        if (item.isEmpty()) {
            item = "capacete";
        }
        acervos[setor].guardar(item);
        System.out.println("Item '" + item + "' guardado em " + NOMES[setor] + ".");
    }

    private void listarAchados() {
        for (int i = 0; i < NOMES.length; i++) {
            System.out.println(NOMES[i] + ": " + acervos[i].listar());
        }
    }

    private void mostrarCorrente() {
        System.out.print("Aluno");
        for (int indice : ordem) {
            System.out.print(" -> " + NOMES[indice]);
        }
        System.out.println();
    }

    private void mudarOrdem() {
        System.out.println("Digite os 4 setores na novaordem.");
        List<Integer> novaOrdem = new ArrayList<>();
        for (int posicao = 1; posicao <= NOMES.length; posicao++) {
            int setor = escolherSetor();
            if (setor == -1 || novaOrdem.contains(setor)) {
                System.out.println("Setor inválido ou repetido. A ordem não foi alterada.");
                return;
            }
            novaOrdem.add(setor);
        }
        ordem = novaOrdem;
        montarCorrente();
        mostrarCorrente();
    }

    private int escolherSetor() {
        for (int i = 0; i < NOMES.length; i++) {
            System.out.println((i + 1) + " - " + NOMES[i]);
        }
        int numero = lerNumero("Setor: ");
        if (numero < 1 || numero > NOMES.length) {
            System.out.println("Setor inválido.");
            return -1;
        }
        return numero - 1;
    }

    private int lerNumero(String texto) {
        System.out.print(texto);
        try {
            return Integer.parseInt(teclado.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void montarCorrente() {
        List<Handler> elos = new ArrayList<>();
        for (int indice : ordem) {
            elos.add(setores[indice]);
        }
        aluno = new Aluno("Aluno", Corrente.montar(elos));
    }
}
