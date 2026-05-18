import java.util.*;

public class SomaSubconjuntos_Primeira {

    public static long iteracoes = 0;
    public static boolean encontrou = false;

    public static void resolver(
            int[] conjunto,
            int indice,
            List<Integer> atual,
            int soma) {

        iteracoes++;

        if (encontrou)
            return;

        // subconjunto não vazio com soma zero
        if (!atual.isEmpty() && soma == 0) {

            encontrou = true;

            System.out.println("Subconjunto encontrado:");
            System.out.println(atual);

            return;
        }

        if (indice == conjunto.length)
            return;

        // inclui
        atual.add(conjunto[indice]);

        resolver(
                conjunto,
                indice + 1,
                atual,
                soma + conjunto[indice]);

        // remove
        atual.remove(atual.size() - 1);

        // não inclui
        resolver(
                conjunto,
                indice + 1,
                atual,
                soma);
    }

    public static void main(String[] args) {

        int[] conjunto = {-7, -3, -2, 5, 8};

        long inicio = System.nanoTime();

        resolver(conjunto, 0,
                new ArrayList<>(), 0);

        long fim = System.nanoTime();

        System.out.println("\nIterações: " + iteracoes);

        System.out.println("Tempo(ms): " +
                ((fim - inicio) / 1_000_000.0));
    }
}