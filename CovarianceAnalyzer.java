import java.util.List;

class CovarianceAnalyzer implements Analyzer {

    public double analyze(List<double[]> data, double param) {
        double meanX = data.stream().mapToDouble(r -> r[0]).average().orElse(0);
        double meanY = data.stream().mapToDouble(r -> r[1]).average().orElse(0);

        return data.stream()
                .mapToDouble(r -> (r[0] - meanX) * (r[1] - meanY))
                .average()
                .orElse(0);
    }
}
