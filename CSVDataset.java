import java.io.*;

class CSVDataset extends Dataset {

    public void load(String fileName) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(fileName));
        String line;

        while ((line = br.readLine()) != null) {
            String[] parts = line.split(",");
            double[] row = new double[parts.length];

            for (int i = 0; i < parts.length; i++) {
                row[i] = Double.parseDouble(parts[i]);
            }
            data.add(row);
        }
        br.close();
    }
}
