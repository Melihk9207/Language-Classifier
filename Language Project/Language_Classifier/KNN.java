package Language_Classifier;

import java.util.ArrayList;
import java.util.List;

public class KNN {

    private static double dist(double[] a, double[] b) {
        double s = 0;
        for (int i = 0; i < 26; i++) {
            double d = a[i] - b[i];
            s += d * d;
        }
        return Math.sqrt(s);
    }

    public static String predict(List<String> labels, List<double[]> freqs, double[] unknown, int k) {

        List<Double> distances = new ArrayList<>();

        for (int i = 0; i < freqs.size(); i++) {
            distances.add(dist(freqs.get(i), unknown));
        }

        int pl = 0;
        int en = 0;
        int es = 0;

        for (int step = 0; step < k; step++) {
            double mindistance = Double.MAX_VALUE;
            int index = -1;

            for (int i = 0; i < distances.size(); i++) {
                if (distances.get(i) < mindistance) {
                    mindistance = distances.get(i);
                    index = i;
                }
            }

            String label = labels.get(index);
            if (label.equals("PL")) pl++;
            else if (label.equals("EN")) en++;
            else if (label.equals("ES")) es++;
            distances.set(index, Double.MAX_VALUE);
        }

        if (pl >= en && pl >= es) return "PL";
        if (en >= pl && en >= es) return "EN";
        return "ES";
    }
}