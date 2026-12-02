# Perdi meu capacete (Chain of Responsibility)

Demonstração em Java do padrão Chain of Responsibility. O pedido do aluno passa por uma corrente:
Secretaria, Prefeitura do Campus, Porteiro e Setor de Acompanhamento Interno. Cada setor procura
o item e, se não achar, passa o pedido para o próximo.

Como usar o menu: [docs/COMANDOS.md](docs/COMANDOS.md)

## Requisitos

Java 17 ou superior. Confira com `java -version`. Não precisa de Maven nem de bibliotecas externas.

## Como rodar

Linux e macOS: `./run.sh`  (ou `bash run.sh`)

Windows: `run.bat`

## Estrutura (src/capacete)

- Handler: elo abstrato, guarda o proximo e define analisar()
- Secretaria, PrefeituraDoCampus, Porteiro, SetorDeAcompanhamentoInterno: elos concretos
- Aluno: cliente, inicia o pedido no primeiro elo
- Pedido: o que percorre a corrente
- AcervoDeAchados: itens guardados em cada setor
- Corrente: liga os elos na ordem recebida
- Main: menu de terminal

## Relação com o diagrama de classes

Aluno, Handler, Pedido e os 4 setores seguem o diagrama do slide 7. Ficam fora do diagrama:
os construtores, o método privado localizouCapacete, o toString() do Pedido (devolve o status)
e as classes de apoio AcervoDeAchados, Corrente e Main.
