import java.util.HashSet;
import java.util.Set;

public class AgenteBaseadoEmObjetivos implements agente {
    private int x, y;
    private Ambiente ambiente;
    private String ultimoPercepto = "";
    private Set<String> visitados;

    public AgenteBaseadoEmObjetivos(Ambiente ambiente) {
        this.ambiente = ambiente;
        this.x = 0; // começa no canto superior esquerdo
        this.y = 0;
        this.visitados = new HashSet<String>();
    }

    @Override
    public String agir() {
        String pos = x + "," + y;
        visitados.add(pos);

        //Objetivo principal: limpar tudo
        if (ambiente.estaSujoBool(x, y)) {
            ambiente.limpar(x, y);
            return "Limpando célula (" + x + "," + y + ")";
        }

        //Se já atingimos o objetivo (não há mais sujeira), podemos encerrar
        if (objetivoAlcancado()) {
            return "Objetivo alcançado: todas as células estão limpas!";
        } else if (y + 1 < ambiente.getColunas()) {//Caso contrário, mover-se coluna
            y++; // move para direita
            return "Movendo para (" + x + "," + y + ")";
        } else if (x + 1 < ambiente.getLinhas()) {//Caso contrário, mover-se linha
            x++;  // desce para a próxima linha
            y = 0; // volta para a primeira coluna
            return "Descendo para linha " + x;
        } else {// Se chegou até aqui e ainda existe sujeira, reinicia varredura
            x = 0;
            y = 0;
            return "Reiniciando varredura no ambiente";
        }
    }

    @Override
    public String perceber(String percepto) {
        ultimoPercepto = percepto;
        String pos = x + "," + y;
        visitados.add(pos);
        return "Percebi que a célula (" + x + "," + y + ") está " + percepto;
    }

    // Verificar tudo sobre ambiente conhecida se tem sujeira
    private boolean objetivoAlcancado() {
        for (int i = 0; i < ambiente.getLinhas(); i++) {
            for (int j = 0; j < ambiente.getColunas(); j++) {
                if (ambiente.estaSujoBool(i, j)) {
                    return false; // ainda existe sujeira
                }
            }
        }
        return true; // ambiente limpo
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public Ambiente getAmbiente() {
        return ambiente;
    }

    public void setAmbiente(Ambiente ambiente) {
        this.ambiente = ambiente;
    }

    public String getUltimoPercepto() {
        return ultimoPercepto;
    }

    public void setUltimoPercepto(String ultimoPercepto) {
        this.ultimoPercepto = ultimoPercepto;
    }

    public Set<String> getVisitados() {
        return visitados;
    }

    public void setVisitados(Set<String> visitados) {
        this.visitados = visitados;
    }
}
