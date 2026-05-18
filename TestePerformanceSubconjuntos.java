import java.util.*;

public class TestePerformanceSubconjuntos {

    // Gera conjunto aleatório
    public static int[] gerarConjunto(int tamanho) {

        Random r = new Random();

        int[] v = new int[tamanho];

        for (int i = 0; i < tamanho; i++) {

            v[i] = r.nextInt(201) - 100;
        }

        return v;
    }

    public static void main(String[] args) {

        int[] tamanhos = {10, 20, 50, 100};

        for (int t : tamanhos) {

            int[] conjunto = gerarConjunto(t);

            System.out.println("\n========================");
            System.out.println("Tamanho: " + t);

            // RESETA contadores
            SomaSubconjuntos_Primeira.iteracoes = 0;
            SomaSubconjuntos_Primeira.encontrou = false;

            long inicio = System.nanoTime();

            SomaSubconjuntos_Primeira.resolver(
                    conjunto,
                    0,
                    new ArrayList<>(),
                    0);

            long fim = System.nanoTime();

            double tempo =
                    (fim - inicio) / 1_000_000.0;

            System.out.println(
                    "Iterações: "
                    + SomaSubconjuntos_Primeira.iteracoes);

            System.out.println(
                    "Tempo(ms): " + tempo);
        }
    }
}