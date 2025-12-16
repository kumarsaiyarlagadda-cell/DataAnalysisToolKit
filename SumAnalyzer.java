import java.util.List;

class SumAnalyzer implements Analyzer {

    public double analyze(List<double[]> data, double param) {
        return data.stream()
                .mapToDouble(r -> r[0])
                .sum();
    }
}
