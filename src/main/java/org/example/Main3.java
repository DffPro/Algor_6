package org.example;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main3 {
    static void bucketSort(double[] a) {
        int n = a.length;
        if (n <= 1) return;

        List<List<Double>> buckets = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            buckets.add(new ArrayList<>());
        }

        for (double x : a) {
            int idx = (int) (x * n);
            buckets.get(idx).add(x);
        }

        int pos = 0;
        for (List<Double> b : buckets) {
            insertionSort(b);
            for (double x : b) {
                a[pos++] = x;
            }
        }
    }

    static void insertionSort(List<Double> b) {
        for (int i = 1; i < b.size(); i++) {
            double key = b.get(i);
            int j = i - 1;
            while (j >= 0 && b.get(j) > key) {
                b.set(j + 1, b.get(j));
                j--;
            }
            b.set(j + 1, key);
        }
    }

    static boolean isSorted(double[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1] > a[i]) return false;
        }
        return true;
    }

    static void test(double[] input, double[] expected) {
        double[] a = input.clone();
        bucketSort(a);
        System.out.println(Arrays.toString(a)
                + " ожидалось " + Arrays.toString(expected)
                + " -> " + (Arrays.equals(a, expected) && isSorted(a) ? "OK" : "ОШИБКА"));
    }

    public static void main(String[] args) {
        test(new double[]{0.80, 0.20, 0.55, 0.05}, new double[]{0.05, 0.20, 0.55, 0.80});
        test(new double[]{0.33, 0.32, 0.99},       new double[]{0.32, 0.33, 0.99});

        test(new double[]{},                  new double[]{});
        test(new double[]{0.5},               new double[]{0.5});
        test(new double[]{0.0, 0.999, 0.5},   new double[]{0.0, 0.5, 0.999});
        test(new double[]{0.7, 0.7, 0.1},     new double[]{0.1, 0.7, 0.7});
        test(new double[]{0.9, 0.8, 0.7, 0.6},new double[]{0.6, 0.7, 0.8, 0.9});
    }
}