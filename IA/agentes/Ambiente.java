import java.util.Random;

public class Ambiente {
    private int linhas;
    private int colunas;
    private boolean[][] sujo; //Usando em conjunto o linhas e colunas

    //Tamanho do quadrado
    public Ambiente(int linhas, int colunas) {
        this.linhas = linhas;
        this.colunas = colunas;
        this.sujo = new boolean[linhas][colunas];

        // Inicializa o ambiente com sujeira aleatória
        Random rand = new Random();
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                sujo[i][j] = rand.nextBoolean();
            }
        }
    }

    public String estaSujo(int x, int y) {
        return sujo[x][y] ? "Sujo" : "Limpo";
    }

    public boolean estaSujoBool(int x, int y) {
        return sujo[x][y];
    }

    public void limpar(int x, int y) {
        sujo[x][y] = false;
    }

    public int getLinhas() {
        return linhas;
    }

    public int getColunas() {
        return colunas;
    }

    public void mostrarAmbiente() {
        System.out.println("\nAmbiente:");
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                System.out.print(sujo[i][j] ? "[X]" : "[ ]");
            }
            System.out.println();
        }
    }
}

