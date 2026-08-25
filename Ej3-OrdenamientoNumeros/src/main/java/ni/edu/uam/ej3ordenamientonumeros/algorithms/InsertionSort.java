package ni.edu.uam.ej3ordenamientonumeros.algorithms;

import java.util.ArrayList;
import java.util.List;

public class InsertionSort implements SortingAlgorithm {
    @Override
    public String getName() {
        return "Inserción (Insertion Sort)";
    }

    @Override
    public String getDescription() {
        return "Construye la lista ordenada un elemento a la vez, insertando cada valor en su posición correcta.";
    }

    @Override
    public String getTimeComplexity() {
        return "O(n²)";
    }

    @Override
    public SortResult sort(List<Double> input) {
        List<Double> list = new ArrayList<>(input);
        List<String> log = new ArrayList<>();
        long comparisons = 0;
        long swaps = 0;
        int n = list.size();

        log.add("Iniciando Ordenamiento por Inserción con " + n + " elementos.");

        long startTime = System.nanoTime();

        for (int i = 1; i < n; i++) {
            double key = list.get(i);
            int j = i - 1;

            while (j >= 0) {
                comparisons++;
                if (list.get(j) > key) {
                    list.set(j + 1, list.get(j));
                    swaps++;
                    j--;
                } else {
                    break;
                }
            }
            list.set(j + 1, key);
            if (n <= 30) {
                log.add(String.format("Insertado %.2f en la posición %d -> %s", key, j + 1, list.toString()));
            }
        }

        long endTime = System.nanoTime();
        log.add(String.format("Finalizado. Comparaciones: %d, Desplazamientos: %d, Tiempo: %.3f ms",
                comparisons, swaps, (endTime - startTime) / 1_000_000.0));

        return new SortResult(input, list, endTime - startTime, comparisons, swaps, log, getName(), getTimeComplexity());
    }
}
