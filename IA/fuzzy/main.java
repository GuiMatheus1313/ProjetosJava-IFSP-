import java.util.Scanner;

public class main {

    // Função de pertinência trapezoidal
    public static double trapezoidal(double x, double a, double b, double c, double d) {
        // Fora do trapézio: pertinência = 0
        if (x <= a || x >= d)
            return 0.0;
            else if (x >= b && x <= c) //Dentro do platô (entre b e c): pertinência = 1
                return 1.0;
                else if (x > a && x < b) //Trecho de subida (entre a e b): pertinência cresce de 0 até 1
                    return (x - a) / (b - a);
                    else
                        return (d - x) / (d - c); //Trecho de descida (entre c e d): pertinência cai de 1 até 0
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Entrada da temperatura
        System.out.print("Digite a temperatura atual (°C): ");
        double temperatura = sc.nextDouble();

        // Definição dos conjuntos fuzzy (a, b, c, d),
        // cada 1 forma um limite de Conjunto!

        // Frio: forte até 16°C
        double frio = trapezoidal(temperatura, 0, 0, 14, 16);

        // Agradável: entre 16 e 26°C
        double agradavel = trapezoidal(temperatura, 16, 18, 24, 26);

        // Quente: acima de 26°C
        double quente = trapezoidal(temperatura, 26, 28, 40, 40);

        // Imprimir graus de pertinência
        System.out.println("\nGraus de pertinência:");
        System.out.printf("Frio: %.2f\n", frio);
        System.out.printf("Agradável: %.2f\n", agradavel);
        System.out.printf("Quente: %.2f\n", quente);

        // Regras fuzzy para ajuste de pesos (simples, com saída em grau (0..1)
        double necessidadeResfriamento =
                (frio * 0.0 +        // Baixa (0)
                        agradavel * 0.5 +   // Média (0.5)
                        quente * 1.0)       // Alta (1)
                        / (frio + agradavel + quente);

        // Exibir resultado final
        System.out.println("\nNecessidade de resfriamento (0 = nada, 1 = máximo): " +
                String.format("%.2f", necessidadeResfriamento));

        String classificacao;
        if (necessidadeResfriamento < 0.25) {
            classificacao = "Baixa";
        } else if (necessidadeResfriamento < 0.75) {
            classificacao = "Média";
        } else {
            classificacao = "Alta";
        }

        System.out.println("Classificação fuzzy: " + classificacao);

        sc.close();

    }


}
