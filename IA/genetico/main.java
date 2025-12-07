import java.util.*;

public class main {
    //Estruturação AG
    static final int TAM_POP = 10;
    static final int MAX_GERACOES = 10;
    static final double TAXA_MUTACAO = 0.1;

    static Random rand = new Random();

    public static void main(String[] args) {
        //Criando ação
        List<Acao> acoes = Arrays.asList(
                new Acao("PETR4", "Petrobras", 5.2, 20.1, 80.0),
                new Acao("VALE3", "Vale", 7.0, 25.0, 90.0),
                new Acao("ITUB4", "Itaú", 4.5, 18.0, 70.0),
                new Acao("BBDC4", "Bradesco", 3.9, 15.2, 65.0),
                new Acao("ABEV3", "Ambev", 2.5, 10.0, 30.0),
                new Acao("BBAS3", "Banco do Brasil", 6.0, 21.5, 85.0)
        );


        // Cada indivíduo é um vetor booleano indicando quais ações estão incluídas na carteira.
        List<boolean[]> populacao = gerarPopulacaoInicial(acoes.size());

        //Ordenação da população -> torneio + cross over = 1 geração
        for (int ger = 0; ger < MAX_GERACOES; ger++) {
            //Ordenação da pior para melhor
            populacao.sort((a, b) -> Double.compare(fitness(b, acoes), fitness(a, acoes)));

            //Pegar o "melhor"
            boolean[] melhor = populacao.get(0);
            System.out.println("Geração " + ger + " -> Fitness: " + fitness(melhor, acoes));

            // Seleção e reprodução
            List<boolean[]> novaPop = new ArrayList<>();
            novaPop.add(melhor); // mantém o melhor (elitismo)

            while (novaPop.size() < TAM_POP) {
                //Processo para escolher 2 aleatórios e retornar o melhor com o cruzamento genético
                boolean[] pai1 = torneio(populacao, acoes);
                boolean[] pai2 = torneio(populacao, acoes);
                boolean[] filho = crossover(pai1, pai2);
                mutacao(filho);
                novaPop.add(filho);
            }

            //Fim da parte geracional daquela população
            populacao = novaPop;
        }

        //Estando com 10 gerações, pegamos ainda o melhor
        boolean[] melhor = populacao.get(0);
        System.out.println("\nMelhor combinação final:");

        //Demonstrar a população das melhores escolhas ao longo do perfil
        for (int i = 0; i < melhor.length; i++) {
            if (melhor[i]) System.out.println("- " + acoes.get(i).getEmpresa());
        }
        System.out.println("Fitness total: " + fitness(melhor, acoes));

    }


    static List<boolean[]> gerarPopulacaoInicial(int tamanho) {
        //População
        List<boolean[]> pop = new ArrayList<>();
        for (int i = 0; i < TAM_POP; i++) {
            //Definindo tamanho array
            boolean[] individuo = new boolean[tamanho];
            for (int j = 0; j < tamanho; j++) {
                //Inserindo o boolean binário
                individuo[j] = rand.nextBoolean();
            }
            //Adicionando na população
            pop.add(individuo);
        }
        return pop;
    }

    static double fitness(boolean[] individuo, List<Acao> acoes) {
        double soma = 0;
        for (int i = 0; i < individuo.length; i++) {
            if (individuo[i]) soma += acoes.get(i).fitness();
        }
        return soma;
    }

    static boolean[] torneio(List<boolean[]> pop, List<Acao> acoes) {
        //Escolha (Seleção) 2 acoes
        boolean[] a = pop.get(rand.nextInt(pop.size()));
        boolean[] b = pop.get(rand.nextInt(pop.size()));
        //Calcula o fitness e retorna "o melhor"
        return (fitness(a, acoes) > fitness(b, acoes)) ? a : b;
    }

    static boolean[] crossover(boolean[] p1, boolean[] p2) {
        //Cruzamento genético
        boolean[] f = new boolean[p1.length];
        int ponto = rand.nextInt(p1.length);
        for (int i = 0; i < p1.length; i++) {
            f[i] = (i < ponto) ? p1[i] : p2[i];
        }
        return f;
    }

    static void mutacao(boolean[] ind) {
        //Mudar o gene entre True pra False e vice-versa
        for (int i = 0; i < ind.length; i++) {
            if (rand.nextDouble() < TAXA_MUTACAO) {
                ind[i] = !ind[i];
            }
        }
    }


}
