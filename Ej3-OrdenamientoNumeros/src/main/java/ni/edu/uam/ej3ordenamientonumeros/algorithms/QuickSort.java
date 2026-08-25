package ni.edu.uam.ej3ordenamientonumeros.algorithms;

import java.util.ArrayList;
import java.util.List;

public class QuickSort implements SortingAlgorithm {
    private long comparisons = 0;
    private long swaps = 0;

    @Override
    public String getName() {
        return "Quicksort (Ordenamiento Rápido)";
    }

    @Override
    public String getDescription() {
        return "Algoritmo de 'Divide y Vencerás' que selecciona un pivote y particiona la lista en subarreglos menores y mayores.";
    }

    @Override
    public String getTimeComplexity() {
        return "O(n log n)";
    }

    @Override
    public SortResult sort(List<Double> input) {
        List<Double> list = new ArrayList<>(input);
        List<String> log = new ArrayList<>();
        comparisons = 0;
        swaps = 0;

        log.add("Iniciando Quicksort con " + list.size() + " elementos.");
        long startTime = System.nanoTime();

        if (!list.isEmpty()) {
            quickSort(list, 0, list.size() - 1, log);
        }

        long endTime = System.nanoTime();
        log.add(String.format("Finalizado. Comparaciones: %d, Intercambios: %d, Tiempo: %.3f ms",
                comparisons, swaps, (endTime - startTime) / 1_000_000.0));

        return new SortResult(input, list, endTime - startTime, comparisons, swaps, log, getName(), getTimeComplexity());
    }

    private void quickSort(List<Double> list, int low, int high, List<String> log) {
        if (low < high) {
            int pi = partition(list, low, high, log);
            quickSort(list, low, pi - 1, log);
            quickSort(list, pi + 1, high, log);
        }
    }

    private int partition(List<Double> list, int low, int high, List<String> log) {
        double pivot = list.get(high);
        int i = (low - 1);
        for (int j = low; j < high; j++) {
            comparisons++;
            if (list.get(j) < pivot) {
                i++;
                if (i != j) {
                    double temp = list.get(i);
                    list.set(i, list.get(j));
                    list.set(j, temp);
                    swaps++;
                }
            }
        }
        if (i + 1 != high) {
            double temp = list.get(i + 1);
            list.set(i + 1, list.get(high));
            list.set(high, temp);
            swaps++;
        }
        if (list.size() <= 30) {
            log.add(String.format("Partición [%d..%d] Pivote: %.2f en pos %d -> %s",
                    low, high, pivot, i + 1, list.toString()));
        }
        return i + 1;
    }
}
