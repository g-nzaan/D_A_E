package ni.edu.uam.ej3ordenamientonumeros.algorithms;

import java.util.ArrayList;
import java.util.List;

public class BubbleSort implements SortingAlgorithm {
    @Override
    public String getName() {
        return "Burbuja (Bubble Sort)";
    }

    @Override
    public String getDescription() {
        return "Compara elementos adyacentes repetidamente y los intercambia si están en orden incorrecto.";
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

        log.add("Iniciando Ordenamiento por Burbuja con " + n + " elementos.");

        long startTime = System.nanoTime();

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                comparisons++;
                if (list.get(j) > list.get(j + 1)) {
                    double temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                    swaps++;
                    swapped = true;
                    if (n <= 30) {
                        log.add(String.format("Paso (i=%d, j=%d): Intercambio %.2f <-> %.2f -> %s",
                                i, j, temp, list.get(j), list.toString()));
                    }
                }
            }
            if (!swapped) {
                log.add("Optimización: No hubo intercambios en la pasada " + (i + 1) + ". Lista ya ordenada.");
                break;
            }
        }

        long endTime = System.nanoTime();
        log.add(String.format("Finalizado. Comparaciones: %d, Intercambios: %d, Tiempo: %.3f ms",
                comparisons, swaps, (endTime - startTime) / 1_000_000.0));

        return new SortResult(input, list, endTime - startTime, comparisons, swaps, log, getName(), getTimeComplexity());
    }
}
