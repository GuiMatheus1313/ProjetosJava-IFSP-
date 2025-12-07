import java.util.HashSet;
import java.util.Set;

public class AgenteBaseadoEmModelo implements agente{
    private int x, y;
    private Ambiente ambiente;
    private String ultimoPercepto = "";
    private Set<String> visitados; //Estrutura que permite "dados únicos"

    public AgenteBaseadoEmModelo(Ambiente ambiente) {
        this.ambiente = ambiente;
        this.x = 0; // começa no canto superior esquerdo
        this.y = 0;
        this.visitados = new HashSet<String>();
    }

    @Override
    public String agir() {
        String pos = x + "," + y;
        visitados.add(pos);

        //Verificar celula
        if (ambiente.estaSujoBool(x, y)) {
            ambiente.limpar(x, y);
            return "Limpando célula (" + x + "," + y + ")";
        }

        // Procura próxima célula não visitada
        //Defininindo movimentos simples para o agente
        int[][] movimentos = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        for (int[] m : movimentos) { //Pega apenas um movimento
            int novoX = x + m[0];
            int novoY = y + m[1];
            String novaPos = novoX + "," + novoY;

            //Verificação se o agente não vai para fora do ambiente!
            if (novoX >= 0 && novoX < ambiente.getLinhas() &&
                    novoY >= 0 && novoY < ambiente.getColunas() &&
                    !visitados.contains(novaPos)) {
                x = novoX;
                y = novoY;
                return "Movendo para (" + x + "," + y + ")";
            }
        }

        return "Nenhuma ação disponível: todas as células visitadas.";
    }

    public String perceber(String percepto) {
        ultimoPercepto = percepto; //Importante para saber o estado
        String pos = x + "," + y;
        visitados.add(pos);
        return "Percebi que a célula (" + x + "," + y + ") está " + percepto;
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
