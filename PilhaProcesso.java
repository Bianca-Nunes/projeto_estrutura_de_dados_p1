// Esta implementação foi feita especificamente para o tipo Processo.
// Caso seja necessário reutilizar essa estrutura para outros tipos de dados
// Seria preciso reescrever toda a classe alterando o tipo dos elementos armazenados.

public class PilhaProcesso {
    private VetorDinamico vetor;

    public PilhaProcesso() {
        vetor = new VetorDinamico();
    }
    public void push(Processo p) {
        vetor.adicionar(p);
    }
    public Processo pop() {
        if (vetor.tamanho() == 0) {
            throw new PilhaVaziaException();
        }
        return vetor.remover();
    }
    public Processo peek() {
        if (vetor.tamanho() == 0) {
            throw new PilhaVaziaException();
        }
        return vetor.get(vetor.tamanho() - 1);
    }
    public void imprimir() {
        for (int i = vetor.tamanho() - 1; i >= 0; i--) {
            System.out.println(vetor.get(i));
        }
    }
    
}
