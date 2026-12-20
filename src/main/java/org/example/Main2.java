package org.example;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main2 {
    static final int K = 4; // коды: 0, 1, 2, 3

    static void countingSort(int[] a) {
        int[] count = new int[K];

        // 1) считаем, сколько раз встретился каждый код
        for (int x : a) {
            count[x]++;
        }

        // 2) перезаписываем массив: сначала все 0, потом все 1 и т.д.
        int pos = 0;
        for (int code = 0; code < K; code++) {
            for (int j = 0; j < count[code]; j++) {
                a[pos++] = code;
            }
        }
    }

    // Проверка: массив упорядочен по возрастанию
    static boolean isSorted(int[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1] > a[i]) return false;
        }
        return true;
    }

    static void test(int[] input, int[] expected) {
        int[] a = input.clone();
        countingSort(a);
        System.out.println(Arrays.toString(a)
                + " ожидалось " + Arrays.toString(expected)
                + " -> " + (Arrays.equals(a, expected) && isSorted(a) ? "OK" : "ОШИБКА"));
    }

    public static void main(String[] args) {
        test(new int[]{3, 0, 2, 3, 1}, new int[]{0, 1, 2, 3, 3});
        test(new int[]{1, 1, 0, 2},    new int[]{0, 1, 1, 2});

        // Граничные случаи
        test(new int[]{},              new int[]{});
        test(new int[]{2},             new int[]{2});
        test(new int[]{3, 3, 3},       new int[]{3, 3, 3});
        test(new int[]{3, 2, 1, 0},    new int[]{0, 1, 2, 3});
    }
}