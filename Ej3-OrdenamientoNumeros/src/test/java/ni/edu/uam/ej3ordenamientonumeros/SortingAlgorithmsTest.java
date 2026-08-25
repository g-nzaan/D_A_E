package ni.edu.uam.ej3ordenamientonumeros;

import ni.edu.uam.ej3ordenamientonumeros.algorithms.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SortingAlgorithmsTest {

    private List<SortingAlgorithm> algorithms;

    @BeforeEach
    public void setUp() {
        algorithms = Arrays.asList(
                new BubbleSort(),
                new SelectionSort(),
                new InsertionSort(),
                new QuickSort(),
                new MergeSort(),
                new ShellSort()
        );
    }

    @Test
    public void testEmptyList() {
        List<Double> emptyList = new ArrayList<>();
        for (SortingAlgorithm algo : algorithms) {
            SortResult result = algo.sort(emptyList);
            assertTrue(result.getSortedList().isEmpty(), "Fallo en " + algo.getName());
            assertEquals(0, result.getOriginalList().size());
        }
    }

    @Test
    public void testSingleElement() {
        List<Double> single = List.of(42.0);
        for (SortingAlgorithm algo : algorithms) {
            SortResult result = algo.sort(single);
            assertEquals(List.of(42.0), result.getSortedList(), "Fallo en " + algo.getName());
        }
    }

    @Test
    public void testUnsortedList() {
        List<Double> input = List.of(5.4, 2.1, 9.8, 1.0, 7.3, -3.2, 0.0);
        List<Double> expected = List.of(-3.2, 0.0, 1.0, 2.1, 5.4, 7.3, 9.8);

        for (SortingAlgorithm algo : algorithms) {
            SortResult result = algo.sort(input);
            assertEquals(expected, result.getSortedList(), "Fallo en " + algo.getName());
            assertEquals(input, result.getOriginalList(), "El original fue modificado en " + algo.getName());
        }
    }

    @Test
    public void testAlreadySortedList() {
        List<Double> input = List.of(1.0, 2.0, 3.0, 4.0, 5.0);
        for (SortingAlgorithm algo : algorithms) {
            SortResult result = algo.sort(input);
            assertEquals(input, result.getSortedList(), "Fallo en " + algo.getName());
        }
    }

    @Test
    public void testReverseSortedList() {
        List<Double> input = List.of(10.0, 8.0, 6.0, 4.0, 2.0, 0.0);
        List<Double> expected = List.of(0.0, 2.0, 4.0, 6.0, 8.0, 10.0);
        for (SortingAlgorithm algo : algorithms) {
            SortResult result = algo.sort(input);
            assertEquals(expected, result.getSortedList(), "Fallo en " + algo.getName());
        }
    }

    @Test
    public void testDuplicatesAndNegatives() {
        List<Double> input = List.of(-5.0, 3.3, -5.0, 0.0, 3.3, 100.0, -10.0);
        List<Double> expected = List.of(-10.0, -5.0, -5.0, 0.0, 3.3, 3.3, 100.0);
        for (SortingAlgorithm algo : algorithms) {
            SortResult result = algo.sort(input);
            assertEquals(expected, result.getSortedList(), "Fallo en " + algo.getName());
        }
    }
}
