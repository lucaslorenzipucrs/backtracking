import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.*;

public class GerarTabelaCSV {

    // =========================
    // GERADOR DE CONJUNTOS
    // =========================

    public static int[] gerarConjunto(int tamanho) {

        Random r = new Random();

        int[] v = new int[tamanho];

        for (int i = 0; i < tamanho; i++) {

            v[i] = r.nextInt(201) - 100;
        }

        return v;
    }

    // =========================
    // MAIN
    // =========================

    public static void main(String[] args) {

        try {

            PrintWriter csv =
                    new PrintWriter(
                            new FileWriter("resultados.csv"));

            // CABEÇALHO
            csv.println(
                    "Problema,Entrada,Tipo,Iteracoes,Tempo(ms)");

            // =========================================
            // N-RAINHAS PRIMEIRA SOLUÇÃO
            // =========================================

            int[] ns = {4,5,6,7,8,9,10};

            for (int n : ns) {

                NRainhas_Primeira.n = n;
                NRainhas_Primeira.tabuleiro =
                        new int[n];

                NRainhas_Primeira.iteracoes = 0;
                NRainhas_Primeira.encontrou = false;

                long inicio = System.nanoTime();

                NRainhas_Primeira.resolver(0);

                long fim = System.nanoTime();

                double tempo =
                        (fim - inicio) / 1_000_000.0;

                csv.println(
                        "N-Rainhas,"
                        + n
                        + ",Primeira,"
                        + NRainhas_Primeira.iteracoes
                        + ","
                        + tempo);
            }

            // =========================================
            // N-RAINHAS TODAS SOLUÇÕES
            // =========================================

            for (int n : ns) {

                NRainhas_Completo.n = n;

                NRainhas_Completo.tabuleiro =
                        new int[n];

                NRainhas_Completo.iteracoes = 0;

                NRainhas_Completo.solucoes.clear();

                long inicio = System.nanoTime();

                NRainhas_Completo.resolver(0);

                long fim = System.nanoTime();

                double tempo =
                        (fim - inicio) / 1_000_000.0;

                csv.println(
                        "N-Rainhas,"
                        + n
                        + ",Todas,"
                        + NRainhas_Completo.iteracoes
                        + ","
                        + tempo);
            }

            // =========================================
            // SOMA SUBCONJUNTOS
            // =========================================

            int[] tamanhos = {10,20,50,100};

            for (int t : tamanhos) {

                int[] conjunto =
                        gerarConjunto(t);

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

                csv.println(
                        "SomaSubconjuntos,"
                        + t
                        + ",Primeira,"
                        + SomaSubconjuntos_Primeira.iteracoes
                        + ","
                        + tempo);
            }

                // =========================================
                // SOMA SUBCONJUNTOS - TODAS SOLUÇÕES
                // =========================================

                int[] pequenos = {10, 15, 20};

                for (int t : pequenos) {

                int[] conjunto =
                        gerarConjunto(t);

                SomaSubconjuntos_Todos.iteracoes = 0;

                SomaSubconjuntos_Todos.total = 0;

                SomaSubconjuntos_Todos.visitados.clear();

                long inicio = System.nanoTime();

                SomaSubconjuntos_Todos.resolver(
                        conjunto,
                        0,
                        new ArrayList<>(),
                        0);

                long fim = System.nanoTime();

                double tempo =
                        (fim - inicio) / 1_000_000.0;

                csv.println(
                        "SomaSubconjuntos,"
                        + t
                        + ",Todas,"
                        + SomaSubconjuntos_Todos.iteracoes
                        + ","
                        + tempo);
                }

            csv.close();

            System.out.println(
                    "CSV gerado com sucesso!");

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}