import java.util.*;

abstract class Dataset {
    protected List<double[]> data = new ArrayList<>();

    public List<double[]> getData() {
        return data;
    }

    public abstract void load(String fileName) throws Exception;
}
