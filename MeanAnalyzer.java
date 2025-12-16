import java.util.List;

class MeanAnalyzer implements Analyzer {

    public double analyze(List<double[]> data, double param) {
        return data.stream()
                .mapToDouble(r -> r[0])
                .average()
                .orElse(0);
    }
}
