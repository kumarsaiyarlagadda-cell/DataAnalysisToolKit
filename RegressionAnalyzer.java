import java.util.List;

class RegressionAnalyzer implements Analyzer {

    public double analyze(List<double[]> data, double param) {
        double sumXY = data.stream()
                .mapToDouble(r -> r[0] * r[1])
                .sum();

        double sumX2 = data.stream()
                .mapToDouble(r -> r[0] * r[0])
                .sum();

        return sumXY / sumX2;
    }
}
