public class TesteVetor {
    public static void main(String[] args) {
        
        VetorDinamico v = new VetorDinamico(4);

        for(int i = 0; i < 12; i++){
            Processo p = new Processo("João" + i, "Saúde", (i % 3) + 1);
            int capacidadeInicial = v.capacidade();
            v.adicionar(p);
            int capacidadeAtual = v.capacidade();

            System.out.println("Inserindo: " + p);
            System.out.println("Capacidade inicial: " + capacidadeInicial);
            System.out.println("Capacidade atual: " + capacidadeAtual);

            if (capacidadeAtual != capacidadeInicial){
                System.out.println("Redimensionou");
            }
            System.out.println("-------------------------------------");
        }
        while (v.tamanho() > 0) {

            int capacidadeInicial = v.capacidade();
            Processo removido = v.remover();
            int capacidadeAtual = v.capacidade();

            System.out.println("Removendo..");
            System.out.println("Processo removido: " + removido);
            System.out.println("Capacidade inicial: " + capacidadeInicial);
            System.out.println("Capacidade atual: " + capacidadeAtual);  

            if (capacidadeAtual != capacidadeInicial){
                System.out.println("Redimensionou");
            }
            System.out.println("-------------------------------------");
        }
    }
}
