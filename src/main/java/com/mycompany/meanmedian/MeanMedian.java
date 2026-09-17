

package com.mycompany.meanmedian;


import java.util.Arrays;
import java.util.Scanner;

public class MeanMedian {
    public static void main(String[] args) {
        int[] numbers = new int[9];
        Scanner sc = new Scanner(System.in);

        // Input phase: Collect nine integers from the user
        for (int i = 0; i < 9; i++) {
            System.out.print("Input number : " + (i + 1) + "--->" );
            numbers[i] = sc.nextInt();
        }
        // Calculate mean and median
        double mean = calculateMean(numbers);
        double median = calculateMedian(numbers);
        // Output phase: Display entered numbers, mean, and median
        System.out.println("\nNumbers that are entered are:" + Arrays.toString(numbers));
        System.out.println("Mean: " + mean);
        System.out.println("Median: " + median);
    }
    public static double calculateMean(int[] numbers) {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return (double) sum / numbers.length;
    }
    public static double calculateMedian(int[] numbers) {
        Arrays.sort(numbers);
        int n = numbers.length;
        if (n % 2 == 0) {
            double middle1 = numbers[n / 2 - 1];
            double middle2 = numbers[n / 2];
            return (middle1 + middle2) / 2;
        } else {
            return numbers[n / 2];
        }
    }
}//end of class

