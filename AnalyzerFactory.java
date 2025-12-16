class AnalyzerFactory {

    public static Analyzer getAnalyzer(String op) {

        switch (op.toLowerCase()) {
            case "sum": return new SumAnalyzer();
            case "mean":
            case "average": return new MeanAnalyzer();
            case "median": return new MedianAnalyzer();
            case "mode": return new ModeAnalyzer();
            case "variance": return new VarianceAnalyzer();
            case "filter": return new FilterAnalyzer();
            case "aggregation": return new AggregationAnalyzer();
            case "covariance": return new CovarianceAnalyzer();
            case "regression": return new RegressionAnalyzer();
            default: return null;
        }
    }
}
