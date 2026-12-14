
package com.example;

import java.util.Scanner;

public class GradeCalculator {

    public static int calculateTotal(int[] marks) {
        int total = 0;

        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
        }

        return total;
    }

    public static double calculateAverage(int[] marks) {
        return calculateTotal(marks) / 5.0;
    }

    public static String calculateGrade(double average) {

        if (average >= 90)
            return "A";
        else if (average >= 80)
            return "B";
        else if (average >= 70)
            return "C";
        else if (average >= 60)
            return "D";
        else if (average >= 40)
            return "E";
        else
            return "F";
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] marks = new int[5];

        System.out.println("STUDENT GRADE CALCULATOR");

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }

        int total = calculateTotal(marks);
        double average = calculateAverage(marks);
        String grade = calculateGrade(average);

        System.out.println("Total Marks: " + total);
        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);

        sc.close();
    }
}
