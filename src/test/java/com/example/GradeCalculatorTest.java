
package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GradeCalculatorTest {

    @Test
    public void testTotalMarks() {
        int[] marks = {90, 85, 80, 75, 70};

        int total = GradeCalculator.calculateTotal(marks);

        assertEquals(400, total);
    }

    @Test
    public void testAverageMarks() {
        int[] marks = {90, 85, 80, 75, 70};

        double average = GradeCalculator.calculateAverage(marks);

        assertEquals(80.0, average);
    }

    @Test
    public void testGradeA() {
        assertEquals("A", GradeCalculator.calculateGrade(95));
    }

    @Test
    public void testGradeB() {
        assertEquals("B", GradeCalculator.calculateGrade(85));
    }

    @Test
    public void testGradeC() {
        assertEquals("C", GradeCalculator.calculateGrade(75));
    }

    @Test
    public void testGradeD() {
        assertEquals("D", GradeCalculator.calculateGrade(65));
    }

    @Test
    public void testGradeE() {
        assertEquals("E", GradeCalculator.calculateGrade(45));
    }

    @Test
    public void testGradeF() {
        assertEquals("F", GradeCalculator.calculateGrade(30));
    }
}

