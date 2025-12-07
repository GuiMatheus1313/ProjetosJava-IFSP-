


public class main {
    public static void main(String[] args) {
        // Seu código vai aqui
        System.out.println("Olá, mundo!");
        baseadoObjetivos();
        //baseadoModelo();

    }

    public static void simples(){

    }

    public static void baseadoObjetivos(){
        Ambiente ambiente = new Ambiente(4, 4); // Ambiente 3x3
        AgenteBaseadoEmObjetivos agente = new AgenteBaseadoEmObjetivos(ambiente);

        System.out.println("=== Simulação do Agente Baseado em Objetivos (10 iterações) ===");
        ambiente.mostrarAmbiente();

        for (int i = 0; i < 40; i++) { // 10 iterações
            // Percepção do agente
            String percepto = ambiente.estaSujoBool(agente.getX(), agente.getY()) ? "sujo" : "limpo";
            System.out.println("Iteração " + (i+1) + ": " + agente.perceber(percepto));

            // Ação do agente
            String acao = agente.agir();
            System.out.println("Ação: " + acao);

            // Mostrar o estado do ambiente
            ambiente.mostrarAmbiente();

            // Verifica se o objetivo foi alcançado
            if (acao.contains("Objetivo alcançado")) {
                System.out.println("Ambiente totalmente limpo!");
                break;
            }
        }

        System.out.println("Quantidade de locais visitados: "+ agente.getVisitados().size());
    }

    public static void baseadoModelo(){
        Ambiente ambiente = new Ambiente(4, 4); // ambiente 3x3
        AgenteBaseadoEmModelo agente = new AgenteBaseadoEmModelo(ambiente);

        System.out.println("=== Simulação do Agente Baseado em Modelo ===");
        ambiente.mostrarAmbiente();

        for (int i = 0; i < 10; i++) { // 10 passos
            // agente percebe o ambiente
            String percepto = ambiente.estaSujo(agente.getX(), agente.getY()); //Sensor inicial de movimento;
            System.out.println(agente.perceber(percepto)); //Local tá limpo ou sujo?

            // agente age com base no percepto e no modelo interno
            String acao = agente.agir();
            System.out.println(acao);

            ambiente.mostrarAmbiente();

            if (acao.contains("Nenhuma ação")) {
                break;
            }
        }

        System.out.println("Locais visitados: "+ agente.getVisitados());
    }
}
