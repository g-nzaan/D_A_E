package ni.edu.uam.ej3ordenamientonumeros.algorithms;

import java.util.ArrayList;
import java.util.List;

public class ShellSort implements SortingAlgorithm {
    @Override
    public String getName() {
        return "Shell Sort";
    }

    @Override
    public String getDescription() {
        return "Generalización de Insertion Sort que permite intercambiar elementos distantes usando intervalos decrecientes (gap).";
    }

    @Override
    public String getTimeComplexity() {
        return "O(n^1.3)";
    }

    @Override
    public SortResult sort(List<Double> input) {
        List<Double> list = new ArrayList<>(input);
        List<String> log = new ArrayList<>();
        long comparisons = 0;
        long swaps = 0;
        int n = list.size();

        log.add("Iniciando Shell Sort con " + n + " elementos.");

        long startTime = System.nanoTime();

        for (int gap = n / 2; gap > 0; gap /= 2) {
            log.add("Evaluando con intervalo (gap) = " + gap);
            for (int i = gap; i < n; i++) {
                double temp = list.get(i);
                int j;
                for (j = i; j >= gap; j -= gap) {
                    comparisons++;
                    if (list.get(j - gap) > temp) {
                        list.set(j, list.get(j - gap));
                        swaps++;
                    } else {
                        break;
                    }
                }
                list.set(j, temp);
            }
            if (n <= 30) {
                log.add(String.format("Resultado con gap=%d -> %s", gap, list.toString()));
            }
        }

        long endTime = System.nanoTime();
        log.add(String.format("Finalizado. Comparaciones: %d, Desplazamientos: %d, Tiempo: %.3f ms",
                comparisons, swaps, (endTime - startTime) / 1_000_000.0));

        return new SortResult(input, list, endTime - startTime, comparisons, swaps, log, getName(), getTimeComplexity());
    }
}
