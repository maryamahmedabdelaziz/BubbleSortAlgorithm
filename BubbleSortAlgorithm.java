/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bubblesortalgorithm;

/**
 *
 * @author maryamahmed
 */

import java.util.Random;
public class BubbleSortAlgorithm {
    static class Statistics {
        long comparisons = 0;
        long swaps = 0;

        long totalOperations() {
            return comparisons + (3 * swaps);
        }
    }
    
    public static void bubblesort(int[] array, Statistics status) {
        int num = array.length;

        for (int i = 0; i < num - 1; i++) {
            for (int j = 0; j < num - i - 1; j++) {
                status.comparisons++;
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    status.swaps++;
                }
            }
        }
    }
   
    public static void modifiedbubblesort(int[] array,Statistics status) {
        int num = array.length;

        for (int i = 0; i < num - 1; i++) {
            boolean flag = false;
            for (int j = 0; j < num - i - 1; j++) {
                status.comparisons++;
                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                    status.swaps++;
                    flag = true;
                }
            }
            if (!flag) {
                break;
            }
        }
    }
   
    public static int[] randomarray(int num) {
        Random random = new Random();
        int[] array = new int[num];
        for (int i = 0; i < num; i++) {
            array[i] = random.nextInt(100000);
        }
        return array;
    }

    public static void main(String[] args) {
        int[] sizes = {1000, 5000, 10000};
        System.out.printf("%-12s %-15s %-15s %-18s %-12s %-18s%n",
                "Array Size", "Algorithm", "Time (ms)",
                "Comparisons", "Swaps", "Total Operations");
        System.out.println("--------------------------------------------------------------------------------");

        for (int num : sizes) {
            int[] original = randomarray(num);
            
            int[] array1 = original.clone();
            int[] array2 = original.clone();
            Statistics status1 = new Statistics();
            Statistics status2 = new Statistics();

            long begin1 = System.nanoTime();
            bubblesort(array1, status1);
            long finish1 = System.nanoTime();
            double time1 = (finish1 - begin1) / 1_000_000.0;
            
            long begin2 = System.nanoTime();
            modifiedbubblesort(array2, status2);
            long finish2 = System.nanoTime();
            double time2 = (finish2 - begin2) / 1_000_000.0;

            System.out.printf("%-12d %-15s %-15.3f %-18d %-12d %-18d%n",
                    num, "Original", time1,
                    status1.comparisons, status1.swaps,
                    status1.totalOperations());

            System.out.printf("%-12d %-15s %-15.3f %-18d %-12d %-18d%n",
                    num, "Modified", time2,
                    status2.comparisons, status2.swaps,
                    status2.totalOperations());

            System.out.println("--------------------------------------------------------------------------------");
        }
        
        int num = 10000;
        int[] sorted = new int[num];
        for (int i = 0; i < num; i++) {
            sorted[i] = i;
        }
        Statistics best = new Statistics();
        modifiedbubblesort(sorted, best);

        System.out.println("\nBEST CASE TEST (ALREADY SORTED ARRAY)");
        System.out.println("Array Size: " + num);
        System.out.println("Comparisons: " + best.comparisons);
        System.out.println("Swaps: " + best.swaps);
        System.out.println("Total Operations: " +
                best.totalOperations());
    }
}

    

