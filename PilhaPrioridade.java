public class PilhaPrioridade {

    private PilhaProcesso baixa;
    private PilhaProcesso normal;
    private PilhaProcesso urgente;

    public PilhaPrioridade() {
        baixa = new PilhaProcesso();
        normal = new PilhaProcesso();
        urgente = new PilhaProcesso();
    }

    public void push(Processo p) {
        if (p.getPrioridade() == 3) {
            urgente.push(p);
        } else if (p.getPrioridade() == 2) {
            normal.push(p);
        } else {
            baixa.push(p);
        }
    }

    public Processo pop() {
        try {
            return urgente.pop();
        } catch (PilhaVaziaException e1) {
            try {
                return normal.pop();
            } catch (PilhaVaziaException e2) {
                return baixa.pop(); // se estiver vazia, exceção sobe
            }
        }
    }

    public Processo peek() {
        try {
            return urgente.peek();
        } catch (PilhaVaziaException e1) {
            try {
                return normal.peek();
            } catch (PilhaVaziaException e2) {
                return baixa.peek(); // se estiver vazia, exceção sobe
            }
        }
    }

    public int tamanho() {
        return urgenteTamanho() + normalTamanho() + baixaTamanho();
    }

    private int urgenteTamanho() {
        return tamanhoPilha(urgente);
    }

    private int normalTamanho() {
        return tamanhoPilha(normal);
    }

    private int baixaTamanho() {
        return tamanhoPilha(baixa);
    }

    private int tamanhoPilha(PilhaProcesso pilha) {
        int count = 0;
        PilhaProcesso temp = new PilhaProcesso();

        while (true) {
            try {
                Processo p = pilha.pop();
                temp.push(p);
                count++;
            } catch (PilhaVaziaException e) {
                break;
            }
        }

        while (true) {
            try {
                pilha.push(temp.pop());
            } catch (PilhaVaziaException e) {
                break;
            }
        }

        return count;
    }

    public void listar() {
        System.out.println("=== URGENTES ===");
        imprimirSemDestruir(urgente);

        System.out.println("=== NORMAIS ===");
        imprimirSemDestruir(normal);

        System.out.println("=== BAIXA PRIORIDADE ===");
        imprimirSemDestruir(baixa);
    }

    private void imprimirSemDestruir(PilhaProcesso pilha) {
        PilhaProcesso temp = new PilhaProcesso();

        while (true) {
            try {
                Processo p = pilha.pop();
                System.out.println(p);
                temp.push(p);
            } catch (PilhaVaziaException e) {
                break;
            }
        }

        while (true) {
            try {
                pilha.push(temp.pop());
            } catch (PilhaVaziaException e) {
                break;
            }
        }
    }
}