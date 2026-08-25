package ni.edu.uam.ej3ordenamientonumeros.algorithms;

import java.util.List;

/**
 * Interfaz genérica para todos los algoritmos de ordenamiento.
 */
public interface SortingAlgorithm {
    String getName();
    String getDescription();
    String getTimeComplexity();
    SortResult sort(List<Double> input);
}
