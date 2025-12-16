import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        try {
            Scanner sc = new Scanner(System.in);

            System.out.println("Operations:");
            System.out.println("mean, mode, median, variance, sum, average");
            System.out.println("filter, aggregation, covariance, regression");
            System.out.print("Enter operation: ");

            String op = sc.next().trim();

            double param = 0;
            if (op.equalsIgnoreCase("filter")) {
                System.out.print("Enter filter value: ");
                param = sc.nextDouble();
            }

            Dataset dataset = new CSVDataset();
            dataset.load("dataset.csv");

            Analyzer analyzer = AnalyzerFactory.getAnalyzer(op);
            if (analyzer == null) {
                System.out.println("Invalid operation");
                return;
            }

            double result = analyzer.analyze(dataset.getData(), param);

            BufferedWriter bw = new BufferedWriter(new FileWriter("analysis.txt"));
            bw.write(op.toUpperCase() + " RESULT = " + result);
            bw.close();

            System.out.println("Result written to analysis.txt");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
