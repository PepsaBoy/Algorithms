package app;

import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int size = 10;
        int[] array = new int[size];

        Random random = new Random();


        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(100);
        }
        System.out.println("Вхідний масив: " + Arrays.toString(array));

        ArrayUtils.mergeSort(array, 0, array.length - 1);

        System.out.println("Відсортований масив: " + Arrays.toString(array));
        int target = 23;
        int index = ArrayUtils.binarySearch(array, target);
        if (index != -1) {
            System.out.println("Елемент " + target + " знайдено за індексом " + index);
        } else {
            System.out.println("Елемент " + target + " не знайдено у масиві");
        }
    }
}



