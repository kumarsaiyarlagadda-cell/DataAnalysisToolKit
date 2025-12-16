import java.util.List;
import java.util.Map;
import java.util.HashMap;

class ModeAnalyzer implements Analyzer {

    public double analyze(List<double[]> data, double param) {
        Map<Double, Integer> freq = new HashMap<>();

        for (double[] r : data) {
            freq.put(r[0], freq.getOrDefault(r[0], 0) + 1);
        }

        double mode = data.get(0)[0];
        int max = 0;

        for (Map.Entry<Double, Integer> e : freq.entrySet()) {
            if (e.getValue() > max) {
                max = e.getValue();
                mode = e.getKey();
            }
        }
        return mode;
    }
}
