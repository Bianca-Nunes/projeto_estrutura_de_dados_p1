public class TestePrioridade {

    public static void main(String[] args) {

        CentralAtendimento central = new CentralAtendimento();

        // Abertura fora de ordem de prioridade
        central.abrirProcesso(new Processo("Ana", "Financeiro", 1));  
        central.abrirProcesso(new Processo("Bruno", "Saúde", 2));      
        central.abrirProcesso(new Processo("Carlos", "Urgente", 3));   
        central.abrirProcesso(new Processo("Daniela", "Suporte", 1));  
        central.abrirProcesso(new Processo("Eduardo", "TI", 3));      

        System.out.println("\n=== LISTA DE PENDENTES ===");
        central.listarPendentes();

        System.out.println("\n=== ATENDIMENTOS ===");

        try {
            while (true) {
                Processo p = central.atenderProximo();
                System.out.println("Atendido: " + p);
            }
        } catch (PilhaVaziaException e) {
            System.out.println("\nTodos os processos foram atendidos.");
        }
    }
}
