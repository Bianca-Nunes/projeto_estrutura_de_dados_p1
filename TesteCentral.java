import java.util.Scanner;

public class TesteCentral {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CentralAtendimento central = new CentralAtendimento();

        int opcao;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Abrir processo");
            System.out.println("2 - Atender proximo");
            System.out.println("3 - Desfazer ultimo atendimento");
            System.out.println("4 - Listar pendentes");
            System.out.println("5 - Listar historico");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {

                case 1:
                    System.out.print("Solicitante: ");
                    String nome = sc.nextLine();

                    System.out.print("Tipo de servico: ");
                    String tipo = sc.nextLine();

                    System.out.print("Prioridade (1=Baixa, 2=Normal, 3=Urgente): ");
                    int prioridade = sc.nextInt();
                    sc.nextLine();

                    Processo p = new Processo(nome, tipo, prioridade);
                    central.abrirProcesso(p);

                    System.out.println("Processo aberto com sucesso!");
                    break;

                case 2:
                    try {
                        Processo atendido = central.atenderProximo();
                        System.out.println("Atendido: " + atendido);
                    } catch (PilhaVaziaException e) {
                        System.out.println("Erro: nao ha processos pendentes!");
                    }
                    break;

                case 3:
                    try {
                        central.desfazerUltimoAtendimento();
                        System.out.println("Ultimo atendimento desfeito!");
                    } catch (PilhaVaziaException e) {
                        System.out.println("Erro: nao ha historico para desfazer!");
                    }
                    break;

                case 4:
                    central.listarPendentes();
                    break;

                case 5:
                    central.listarHistorico();
                    break;

                case 0:
                    System.out.println("Encerrando...");
                    break;

                default:
                    System.out.println("Opcao invalida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
