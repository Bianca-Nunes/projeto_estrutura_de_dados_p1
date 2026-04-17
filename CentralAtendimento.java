public class CentralAtendimento {
   
    private PilhaProcesso pendentes;
    private PilhaProcesso historico;

    public CentralAtendimento() {
        pendentes = new PilhaProcesso();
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
        System.out.println("=== Pendentes ===");
        pendentes.imprimir();
    }
    public void listarHistorico() {
        System.out.println("=== Histórico ===");
        historico.imprimir();
    }
}

