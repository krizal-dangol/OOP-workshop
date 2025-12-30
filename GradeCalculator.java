package workshop7;

public class GradeCalculator {
    public double calculateAverage(int[] grade) {
        int sum = 0;
        for (int g : grade) sum += g;
        return (double) sum / grade.length;
    }
}
