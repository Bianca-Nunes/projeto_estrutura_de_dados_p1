public class VetorDinamico {
    private Processo elementos [];
    private int ocupacao = 0;
    private int capacidadeInicial;

    public VetorDinamico() {
        elementos = new Processo[4];
        ocupacao = 0;
        capacidadeInicial = 4;
    }
    public VetorDinamico (int capacidade) {
        elementos = new Processo[capacidade];
        capacidadeInicial = capacidade;
        ocupacao = 0;
    }
    public void adicionar(Processo processo) {
        if (ocupacao == elementos.length){
            redimensionar(elementos.length * 2);
        }
        elementos[ocupacao] = processo;
        ocupacao++; 
    }
    public void redimensionar(int novaCapacidade){
        Processo temp [] = new Processo[novaCapacidade];
        for(int i =0; i<ocupacao; i++){
            temp[i] = elementos[i];
        }
        elementos = temp;   
    }
    public Processo remover(){
        if(ocupacao == 0) {
            return null;
        }
        Processo removido = elementos[ocupacao-1];
        ocupacao--;
        if (ocupacao < elementos.length / 4) {
        int novaCapacidade = elementos.length / 2;

            if (novaCapacidade >= capacidadeInicial) {
                redimensionar(novaCapacidade);
            }
        }
        return removido;
    }
    public void listar() {
        for (int i = 0; i<ocupacao; i++) {
            System.out.println(elementos[i]);
        }
    }
    public int buscarPorProtocolo(int protocolo){
        for (int i=0; i<ocupacao; i++){
            if(elementos[i].getProtocolo() == protocolo){
                return i;
            }
        }
        return -1;
    }
    public int capacidade(){
        return elementos.length;
    }
    public int tamanho(){
        return ocupacao;
    }
    public Processo get(int indice) {
        if (indice < 0 || indice >= ocupacao) {
        return null;
        }
        return elementos[indice];
    }
    public class PilhaVaziaException extends RuntimeException {
        public PilhaVaziaException() {
            super("Pilha está vazia!");
        }
    }
}   
