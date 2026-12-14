
public class simplecalculator {

    public double calculateAverage(int mark1,
                                   int mark2,
                                   int mark3) {

        if (mark1 < 0 || mark2 < 0 || mark3 < 0 ||
            mark1 > 100 || mark2 > 100 || mark3 > 100) {
            throw new IllegalArgumentException(
                "Marks must be between 0 and 100"
            );
        }

        double average = (mark1 + mark2 + mark3) / 3.0;

        return average;
    }

    public static void main(String[] args) {

        simplecalculator calculator = new simplecalculator();

        int mark1 = 80;
        int mark2 = 90;
        int mark3 = 70;

        double result = calculator.calculateAverage(
            mark1, mark2, mark3
        );

        System.out.println("Devopscie2 Average Marks Calculator");
        System.out.println("Mark 1: " + mark1);
        System.out.println("Mark 2: " + mark2);
        System.out.println("Mark 3: " + mark3);
        System.out.println("Average Marks: " + result);
    }
}
