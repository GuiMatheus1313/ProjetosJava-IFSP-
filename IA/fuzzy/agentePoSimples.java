
public class agentePoSimples implements agente{
    private String localAtual = "A";
    private boolean sujoA = true;
    private boolean sujoB = true;

    @Override
    public String agir() {
        return "";
    }

    //Basicamente o OUTPUT
    @Override
    public String perceber(String percepto) {
        return "Percebi que o local " + localAtual + " está " + percepto;
    }


    //Entrada de ações ou INPUT que é o processamento
    public String agir(String acao) {
        if (acao.equals("limpar")) {
            if (localAtual.equals("A") && sujoA) {
                sujoA = false;
                return "Limpando local A.";
            } else if (localAtual.equals("B") && sujoB) {
                sujoB = false;
                return "Limpando local B.";
            } else {
                return "Nada para limpar aqui.";
            }
        } else if (acao.equals("mover")) {
            localAtual = localAtual.equals("A") ? "B" : "A";
            return "Movendo para o local " + localAtual;
        }
        return "Ação desconhecida.";
    }
}

