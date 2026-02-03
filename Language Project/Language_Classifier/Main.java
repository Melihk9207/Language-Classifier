package Language_Classifier;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) throws Exception {

        List<String> labels = new ArrayList<>();
        List<double[]> freqs = new ArrayList<>();

        Reader.loadTraining("training", labels, freqs);

        double[] unknown = Reader.getFreq(Path.of("unknown.txt"));

        String result = KNN.predict(labels, freqs, unknown, 3);
        System.out.println("\n");
        System.out.println("\n");
        System.out.println("\n");
        System.out.println("\n");
        System.out.println("\n");
        System.out.println("Predicted Result = " + result);
        System.out.println("\n");
        System.out.println("\n");
    }
}