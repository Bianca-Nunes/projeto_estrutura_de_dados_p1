public class CentralAtendimento {

    private PilhaPrioridade pendentes;
    private PilhaProcesso historico;

    public CentralAtendimento() {
        pendentes = new PilhaPrioridade();
        historico = new PilhaProcesso();
    }

    public void abrirProcesso(Processo p) {
        pendentes.push(p);

        while (true) {
            try {
                historico.pop();
            } catch (PilhaVaziaException e) {
                break;
            }
        }
    }
    public Processo atenderProximo() {
        Processo p = pendentes.pop();
        historico.push(p);
        return p;
    }
    public void desfazerUltimoAtendimento() {
        Processo p = historico.pop();
        pendentes.push(p);
    }
    public void listarPendentes() {
        System.out.println("=== Pendentes (por prioridade) ===");
        pendentes.listar();
    }
    public void listarHistorico() {
        System.out.println("=== Histórico ===");
        historico.imprimir();
    }
}