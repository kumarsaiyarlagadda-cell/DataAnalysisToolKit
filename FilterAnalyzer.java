import java.util.List;

class FilterAnalyzer implements Analyzer {

    public double analyze(List<double[]> data, double param) {
        return data.stream()
                .filter(r -> r[0] > param)
                .count();
    }
}
