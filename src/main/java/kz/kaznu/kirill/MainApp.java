package kz.kaznu.kirill;

import java.util.Arrays;

public class MainApp {
    public static void main(String[] args) {
        int[] arr1 = {1, 6, 3, 8, 10, 2};
        repeatString(3, "Повторяешься");
        sumBiggestThanFive(arr1);
        int[] arr2 = new int[5];
        fillArray(7, arr2);
        System.out.println("Заполнили: " + Arrays.toString(arr2));
        int[] arr3 = {1, 2, 3, 4, 5};
        incrementArray(5, arr3);
        System.out.println("Сложение даёт: " + Arrays.toString(arr3));
        int[] arr4 = {10, 20, 5, 5, 1, 2};
        compareHalves(arr4);
    }
    public static void repeatString(int count, String text) {
        for (int i = 0; i < count; i++) {
            System.out.println(text);
        }
    }
    public static void sumBiggestThanFive(int[] arr) {
        int sum = 0;
        for (int num : arr) {
            if (num > 5) {
                sum += num;
            }
        }
        System.out.println("Сумма элементов, больших 5: " + sum);
    }
    public static void fillArray(int value, int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] = value;
        }
    }
    public static void incrementArray(int delta, int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            arr[i] += delta;
        }
    }
    public static void compareHalves(int[] arr) {
        int sum1 = 0, sum2 = 0;
        for (int i = 0; i < arr.length / 2; i++) {
            sum1 += arr[i];
        }
        for (int i = arr.length/2; i < arr.length; i++) {
            sum2 += arr[i];
        }
        if (sum1 > sum2) {
            System.out.println("Сумма первой половины больше: " + sum1);
        } else if (sum2 > sum1) {
            System.out.println("Сумма второй половины больше: " + sum2);
        } else {
            System.out.println("Суммы половин равны: " + sum1);
        }
    }
}
