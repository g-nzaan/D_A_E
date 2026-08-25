package ni.edu.uam.ej3ordenamientonumeros.algorithms;

import java.util.ArrayList;
import java.util.List;

public class SelectionSort implements SortingAlgorithm {
    @Override
    public String getName() {
        return "Selección (Selection Sort)";
    }

    @Override
    public String getDescription() {
        return "Busca repetidamente el elemento mínimo de la parte no ordenada y lo coloca al principio.";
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

        log.add("Iniciando Ordenamiento por Selección con " + n + " elementos.");

        long startTime = System.nanoTime();

        for (int i = 0; i < n - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < n; j++) {
                comparisons++;
                if (list.get(j) < list.get(minIdx)) {
                    minIdx = j;
                }
            }
            if (minIdx != i) {
                double temp = list.get(i);
                list.set(i, list.get(minIdx));
                list.set(minIdx, temp);
                swaps++;
                if (n <= 30) {
                    log.add(String.format("Mínimo encontrado %.2f en pos %d. Intercambio con pos %d -> %s",
                            list.get(i), minIdx, i, list.toString()));
                }
            }
        }

        long endTime = System.nanoTime();
        log.add(String.format("Finalizado. Comparaciones: %d, Intercambios: %d, Tiempo: %.3f ms",
                comparisons, swaps, (endTime - startTime) / 1_000_000.0));

        return new SortResult(input, list, endTime - startTime, comparisons, swaps, log, getName(), getTimeComplexity());
    }
}
