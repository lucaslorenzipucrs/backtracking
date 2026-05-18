import java.util.*;

public class NRainhas_Completo {

    public static int n;
    public static int[] tabuleiro;
    public static List<int[]> solucoes = new ArrayList<>();
    public static long iteracoes = 0;

    // Verifica se pode colocar rainha em (linha, coluna)
    public static boolean seguro(int linha, int coluna) {

        for (int i = 0; i < linha; i++) {
            iteracoes++;

            // mesma coluna
            if (tabuleiro[i] == coluna) {
                return false;
            }

            // diagonal principal/secundária
            if (Math.abs(i - linha) == Math.abs(tabuleiro[i] - coluna)) {
                return false;
            }
        }

        return true;
    }

    // Backtracking
    public static void resolver(int linha) {

        // encontrou solução
        if (linha == n) {
            solucoes.add(tabuleiro.clone());
            return;
        }

        // tenta todas as colunas
        for (int coluna = 0; coluna < n; coluna++) {

            iteracoes++;

            if (seguro(linha, coluna)) {

                tabuleiro[linha] = coluna;

                resolver(linha + 1);

                // backtracking acontece automaticamente
            }
        }
    }

    // Imprime tabuleiro
    public static void imprimirSolucao(int[] solucao) {

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (solucao[i] == j) {
                    System.out.print(" Q ");
                } else {
                    System.out.print(" . ");
                }
            }

            System.out.println();
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor de N: ");
        n = sc.nextInt();

        tabuleiro = new int[n];

        long inicio = System.nanoTime();

        resolver(0);

        long fim = System.nanoTime();

        // imprime soluções
        System.out.println("\nTOTAL DE SOLUÇÕES: " + solucoes.size());
        System.out.println();

        int contador = 1;

        for (int[] s : solucoes) {

            System.out.println("Solução " + contador++);
            imprimirSolucao(s);
        }

        System.out.println("Iterações: " + iteracoes);

        double tempoMs = (fim - inicio) / 1_000_000.0;

        System.out.println("Tempo de execução: " + tempoMs + " ms");

        sc.close();
    }
}