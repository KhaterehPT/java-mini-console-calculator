package org.Calculator;

import java.util.ArrayList;

class AdvancedCalculator {
    public static double sum(ArrayList<Double> numbers) {
        double total = 0;
        for (double n : numbers) total += n;
        return total;
    }

    public static double average(ArrayList<Double> numbers) {
        return sum(numbers) / numbers.size();
    }

    public static double max(ArrayList<Double> numbers) {
        double max = numbers.get(0);
        for (double n : numbers) if (n > max) max = n;
        return max;
    }

    public static double min(ArrayList<Double> numbers) {
        double min = numbers.get(0);
        for (double n : numbers) if (n < min) min = n;
        return min;
    }
}
