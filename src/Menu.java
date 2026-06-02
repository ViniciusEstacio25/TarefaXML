import java.util.Scanner;

public class Menu {

    private XmlManager xml = new XmlManager();
    private Scanner sc = new Scanner(System.in);

    public void exibir() {

        int opcao;

        do {

            System.out.println("\nTORNEIO DE TENIS");
            System.out.println("1 - Criar XML");
            System.out.println("2 - Adicionar jogo");
            System.out.println("3 - Listar jogos");
            System.out.println("4 - Alterar placar");
            System.out.println("5 - Alterar quadra");
            System.out.println("6 - Remover jogo");
            System.out.println("7 - Buscar jogo por ID");
            System.out.println("8 - Contar jogos");
            System.out.println("9 - Filtrar por quadra");
            System.out.println("10 - Backup XML");
            System.out.println("11 - Ordenar por ID");
            System.out.println("12 - Ordenar por Jogador");
            System.out.println("0 - Sair");

            System.out.print("Opcao: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:
                    xml.criarXML();
                    break;

                case 2:

                    System.out.print("ID: ");
                    String id = sc.nextLine();

                    System.out.print("Jogador 1: ");
                    String jogador1 = sc.nextLine();

                    System.out.print("Jogador 2: ");
                    String jogador2 = sc.nextLine();

                    System.out.print("Placar: ");
                    String placar = sc.nextLine();

                    System.out.print("Quadra: ");
                    String quadra = sc.nextLine();

                    xml.adicionarJogo(
                            id,
                            jogador1,
                            jogador2,
                            placar,
                            quadra
                    );
                    break;

                case 3:
                    xml.listarJogos();
                    break;

                case 4:

                    System.out.print("ID do jogo: ");
                    String idPlacar = sc.nextLine();

                    System.out.print("Novo placar: ");
                    String novoPlacar = sc.nextLine();

                    xml.alterarPlacar(idPlacar, novoPlacar);
                    break;

                case 5:

                    System.out.print("ID do jogo: ");
                    String idQuadra = sc.nextLine();

                    System.out.print("Nova quadra: ");
                    String novaQuadra = sc.nextLine();

                    xml.alterarQuadra(idQuadra, novaQuadra);
                    break;

                case 6:

                    System.out.print("ID do jogo: ");
                    String idRemover = sc.nextLine();

                    xml.removerJogo(idRemover);
                    break;

                case 7:

                    System.out.print("Digite o ID: ");
                    String idBusca = sc.nextLine();

                    xml.buscarJogoPorId(idBusca);
                    break;

                case 8:
                    xml.contarJogos();
                    break;

                case 9:

                    System.out.print("Digite a quadra: ");
                    String quadraBusca = sc.nextLine();

                    xml.filtrarPorQuadra(quadraBusca);
                    break;

                case 10:
                    xml.criarBackup();
                    break;

                case 11:
                    xml.ordenarPorId();
                    break;

                case 12:
                    xml.ordenarPorJogador();
                    break;

                case 0:
                    System.out.println("Programa encerrado.");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}