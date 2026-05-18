import java.util.*;

public class SomaSubconjuntos_Todos {

    public static long iteracoes = 0;
    public static int total = 0;

    static Set<String> visitados = new HashSet<>();

    public static void resolver(
            int[] conjunto,
            int indice,
            List<Integer> atual,
            int soma) {

        iteracoes++;

        // encontrou solução
        if (!atual.isEmpty() && soma == 0) {

            String chave = atual.toString();

            // evita repetir
            if (!visitados.contains(chave)) {

                visitados.add(chave);

                total++;

                System.out.println(
                        "Solução " + total + ": " + atual);
            }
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

        resolver(
                conjunto,
                0,
                new ArrayList<>(),
                0);

        long fim = System.nanoTime();

        System.out.println("\nTotal: " + total);

        System.out.println("Iterações: " + iteracoes);

        System.out.println("Tempo(ms): " +
                ((fim - inicio) / 1_000_000.0));
    }
}