import java.util.List;

class AggregationAnalyzer implements Analyzer {

    public double analyze(List<double[]> data, double param) {
        return data.stream()
                .map(r -> r[0])
                .reduce(0.0, Double::sum);
    }
}
