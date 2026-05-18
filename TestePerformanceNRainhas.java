public class TestePerformanceNRainhas {

    public static void main(String[] args) {

        int[] tamanhos = {4, 5, 6, 7, 8, 9, 10};

        System.out.println("\n===== PRIMEIRA SOLUÇÃO =====");

        for (int n : tamanhos) {

            NRainhas_Primeira.n = n;
            NRainhas_Primeira.tabuleiro = new int[n];

            NRainhas_Primeira.iteracoes = 0;
            NRainhas_Primeira.encontrou = false;

            long inicio = System.nanoTime();

            NRainhas_Primeira.resolver(0);

            long fim = System.nanoTime();

            double tempo =
                    (fim - inicio) / 1_000_000.0;

            System.out.println(
                    "\nN = " + n);

            System.out.println(
                    "Iterações: "
                    + NRainhas_Primeira.iteracoes);

            System.out.println(
                    "Tempo(ms): " + tempo);
        }

        System.out.println("\n===== TODAS SOLUÇÕES =====");

        for (int n : tamanhos) {

            NRainhas_Completo.n = n;
            NRainhas_Completo.tabuleiro = new int[n];

            NRainhas_Completo.iteracoes = 0;

            NRainhas_Completo.solucoes.clear();

            long inicio = System.nanoTime();

            NRainhas_Completo.resolver(0);

            long fim = System.nanoTime();

            double tempo =
                    (fim - inicio) / 1_000_000.0;

            System.out.println(
                    "\nN = " + n);

            System.out.println(
                    "Soluções: "
                    + NRainhas_Completo.solucoes.size());

            System.out.println(
                    "Iterações: "
                    + NRainhas_Completo.iteracoes);

            System.out.println(
                    "Tempo(ms): " + tempo);
        }
    }
}