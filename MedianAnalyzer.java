import java.util.List;
import java.util.Arrays;

class MedianAnalyzer implements Analyzer {

    public double analyze(List<double[]> data, double param) {
        double[] arr = data.stream()
                .mapToDouble(r -> r[0])
                .sorted()
                .toArray();

        int n = arr.length;
        return (n % 2 == 0)
                ? (arr[n / 2] + arr[n / 2 - 1]) / 2
                : arr[n / 2];
    }
}
