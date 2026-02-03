package Language_Classifier;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Reader {

    public static double[] getFreq(Path path) throws Exception {
        String text = Files.readString(path).toLowerCase();

        int[] count = new int[26];
        int total = 0;

        for (char c : text.toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                count[c - 'a']++;
                total++;
            }
        }

        double[] freq = new double[26];
        if (total == 0) return freq;

        for (int i = 0; i < 26; i++) {
            freq[i] = count[i] / (double) total;
        }
        return freq;
    }

    public static void loadTraining(
            String folder,
            List<String> labels,
            List<double[]> freqs) throws Exception {

        File dir = new File(folder);
        File[] files = dir.listFiles();
        if (files == null) return;

        for (File f : files) {
            if (f.isFile() && f.getName().endsWith(".txt")) {
                labels.add(f.getName().substring(0, 2).toUpperCase());
                freqs.add(getFreq(f.toPath()));
            }
        }
    }
}