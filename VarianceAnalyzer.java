import java.util.List;

class VarianceAnalyzer implements Analyzer {

    public double analyze(List<double[]> data, double param) {
        double mean = data.stream()
                .mapToDouble(r -> r[0])
                .average()
                .orElse(0);

        return data.stream()
                .mapToDouble(r -> Math.pow(r[0] - mean, 2))
                .average()
                .orElse(0);
    }
}
