package org.example;
import java.util.Arrays;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    record Employee(int id, String name) {}

    static void radixSort(Employee[] a) {
        int n = a.length;
        Employee[] out = new Employee[n];

        for (int exp = 1; exp <= 100_000; exp *= 10) {
            int[] count = new int[10];

            for (Employee e : a) {
                count[(e.id() / exp) % 10]++;
            }
            for (int d = 1; d < 10; d++) {
                count[d] += count[d - 1];
            }
            for (int i = n - 1; i >= 0; i--) {
                int digit = (a[i].id() / exp) % 10;
                out[--count[digit]] = a[i];
            }
            System.arraycopy(out, 0, a, 0, n);
        }
    }

    static boolean isSorted(Employee[] a) {
        for (int i = 1; i < a.length; i++) {
            if (a[i - 1].id() > a[i].id()) return false;
        }
        return true;
    }

    static int[] sortIds(int[] ids) {
        Employee[] emps = new Employee[ids.length];
        for (int i = 0; i < ids.length; i++) {
            emps[i] = new Employee(ids[i], "E" + i);
        }
        radixSort(emps);
        return Arrays.stream(emps).mapToInt(Employee::id).toArray();
    }

    public static void main(String[] args) {
        int[] r1 = sortIds(new int[]{120045, 120003, 999999});
        System.out.println(Arrays.toString(r1));  // [120003, 120045, 999999]
        System.out.println(Arrays.equals(r1, new int[]{120003, 120045, 999999}));

        int[] r2 = sortIds(new int[]{7, 100000, 7});
        System.out.println(Arrays.toString(r2));  // [7, 7, 100000]
        System.out.println(Arrays.equals(r2, new int[]{7, 7, 100000}));

        Employee[] st = {
                new Employee(500000, "Иван"),
                new Employee(100000, "Анна"),
                new Employee(500000, "Пётр"),
                new Employee(100000, "Мария")
        };
        radixSort(st);
        for (Employee e : st) System.out.println(e);
        System.out.println("Отсортировано: " + isSorted(st));
    }
}