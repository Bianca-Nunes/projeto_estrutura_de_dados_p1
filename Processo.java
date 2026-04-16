public class Processo {

    private int protocolo;
    private String solicitante;
    private String tipoServico;
    private int prioridade;
    private String dataHora;
    private static int contador = 0;

    public Processo(String solicitante, String tipoServico, int prioridade){
        contador++;
        this.protocolo = contador;
        this.solicitante = solicitante;
        this.tipoServico = tipoServico;
        this.prioridade = prioridade;
    }
    public int getProtocolo (){
        return protocolo;
    }
    public String getSolicitante (){
        return solicitante;
    }
    public String getTipoServico (){
        return tipoServico;
    }
    public int getPrioridade (){
        return prioridade;
    }
    public String getDataHora (){
        return dataHora;
    }
    public void setSolicitante (String solicitante){
        this.solicitante = solicitante;
    } 
    public void setTipoServico (String tipoServico){
        this.tipoServico = tipoServico;
    } 
    public void setPrioridade (int prioridade){
        this.prioridade = prioridade;
    } 
    public void setDataHora (String dataHora){
        this.dataHora = dataHora;
    }
    @Override
    public String toString() {
        String nivel;

        if (prioridade == 1){
            nivel = "Baixa";
        }else if (prioridade == 2){
            nivel = "Normal";
        }else if(prioridade == 3){
            nivel = "Urgente";
        }else {
            nivel = "Desconhecida";
        }
        return "[#" + protocolo + "] " + solicitante + " | " + tipoServico + " | " + nivel + " | " + dataHora;
    }
    @Override
    public boolean equals(Object objeto){ // recebe um objeto qualquer

        if(objeto == null){
            return false;
        }
        if(!(objeto instanceof Processo)){ // Objeto é um objeto do tipo processo ?
            return false;
        }

        Processo outro = (Processo) objeto; //Converte do tipo genérico para o tipo processo
        return this. protocolo == outro.protocolo; //Compara protocolos
    }
}