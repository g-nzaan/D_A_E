package ni.edu.uam.ej3ordenamientonumeros.algorithms;

import java.util.ArrayList;
import java.util.List;

public class MergeSort implements SortingAlgorithm {
    private long comparisons = 0;
    private long swaps = 0;

    @Override
    public String getName() {
        return "Mergesort (Ordenamiento por Mezcla)";
    }

    @Override
    public String getDescription() {
        return "Divide recursivamente la lista a la mitad, ordena cada mitad y luego combina (mezcla) los subarreglos ordenados.";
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

        log.add("Iniciando Mergesort con " + list.size() + " elementos.");
        long startTime = System.nanoTime();

        if (!list.isEmpty()) {
            mergeSort(list, 0, list.size() - 1, log);
        }

        long endTime = System.nanoTime();
        log.add(String.format("Finalizado. Comparaciones: %d, Copias/Movimientos: %d, Tiempo: %.3f ms",
                comparisons, swaps, (endTime - startTime) / 1_000_000.0));

        return new SortResult(input, list, endTime - startTime, comparisons, swaps, log, getName(), getTimeComplexity());
    }

    private void mergeSort(List<Double> list, int l, int r, List<String> log) {
        if (l < r) {
            int m = l + (r - l) / 2;
            mergeSort(list, l, m, log);
            mergeSort(list, m + 1, r, log);
            merge(list, l, m, r, log);
        }
    }

    private void merge(List<Double> list, int l, int m, int r, List<String> log) {
        int n1 = m - l + 1;
        int n2 = r - m;

        List<Double> L = new ArrayList<>(n1);
        List<Double> R = new ArrayList<>(n2);

        for (int i = 0; i < n1; ++i) L.add(list.get(l + i));
        for (int j = 0; j < n2; ++j) R.add(list.get(m + 1 + j));

        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            comparisons++;
            if (L.get(i) <= R.get(j)) {
                list.set(k, L.get(i));
                i++;
            } else {
                list.set(k, R.get(j));
                j++;
            }
            swaps++;
            k++;
        }

        while (i < n1) {
            list.set(k, L.get(i));
            i++;
            k++;
            swaps++;
        }

        while (j < n2) {
            list.set(k, R.get(j));
            j++;
            k++;
            swaps++;
        }

        if (list.size() <= 30) {
            log.add(String.format("Mezclados rangos [%d..%d] y [%d..%d] -> %s", l, m, m + 1, r, list.toString()));
        }
    }
}
