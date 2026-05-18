import java.util.*;

public class NRainhas_Primeira {

    public static int n;
    public static int[] tabuleiro;
    public static long iteracoes = 0;
    public static boolean encontrou = false;

    public static boolean seguro(int linha, int coluna) {

        for (int i = 0; i < linha; i++) {

            iteracoes++;

            // mesma coluna
            if (tabuleiro[i] == coluna)
                return false;

            // diagonais
            if (Math.abs(i - linha) == Math.abs(tabuleiro[i] - coluna))
                return false;
        }

        return true;
    }

    public static void resolver(int linha) {

        if (encontrou)
            return;

        if (linha == n) {
            encontrou = true;
            imprimir();
            return;
        }

        for (int coluna = 0; coluna < n; coluna++) {

            iteracoes++;

            if (seguro(linha, coluna)) {

                tabuleiro[linha] = coluna;

                resolver(linha + 1);
            }
        }
    }

    public static void imprimir() {

        System.out.println("\nPrimeira solução:\n");

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {

                if (tabuleiro[i] == j)
                    System.out.print(" Q ");
                else
                    System.out.print(" . ");
            }

            System.out.println();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite N: ");
        n = sc.nextInt();

        tabuleiro = new int[n];

        long inicio = System.nanoTime();

        resolver(0);

        long fim = System.nanoTime();

        System.out.println("\nIterações: " + iteracoes);
        System.out.println("Tempo(ms): " +
                ((fim - inicio) / 1_000_000.0));

        sc.close();
    }
}