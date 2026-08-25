package ni.edu.uam.ej3ordenamientonumeros.algorithms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Clase que almacena el resultado del ordenamiento, metadatos, tiempos y traza de ejecución.
 */
public class SortResult {
    private final List<Double> originalList;
    private final List<Double> sortedList;
    private final long executionTimeNs;
    private final long comparisons;
    private final long swaps;
    private final List<String> traceLog;
    private final String algorithmName;
    private final String timeComplexity;

    public SortResult(List<Double> originalList, List<Double> sortedList, long executionTimeNs,
                      long comparisons, long swaps, List<String> traceLog, String algorithmName, String timeComplexity) {
        this.originalList = Collections.unmodifiableList(new ArrayList<>(originalList));
        this.sortedList = Collections.unmodifiableList(new ArrayList<>(sortedList));
        this.executionTimeNs = executionTimeNs;
        this.comparisons = comparisons;
        this.swaps = swaps;
        this.traceLog = Collections.unmodifiableList(new ArrayList<>(traceLog));
        this.algorithmName = algorithmName;
        this.timeComplexity = timeComplexity;
    }

    public List<Double> getOriginalList() {
        return originalList;
    }

    public List<Double> getSortedList() {
        return sortedList;
    }

    public long getExecutionTimeNs() {
        return executionTimeNs;
    }

    public double getExecutionTimeMs() {
        return executionTimeNs / 1_000_000.0;
    }

    public long getComparisons() {
        return comparisons;
    }

    public long getSwaps() {
        return swaps;
    }

    public List<String> getTraceLog() {
        return traceLog;
    }

    public String getAlgorithmName() {
        return algorithmName;
    }

    public String getTimeComplexity() {
        return timeComplexity;
    }
}
