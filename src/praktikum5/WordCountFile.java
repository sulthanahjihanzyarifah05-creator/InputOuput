
package praktikum5;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class WordCountFile {
    public static void main(String[] args) {
        try {
            // Baca file input
            BufferedReader reader = Files.newBufferedReader(Paths.get("src/input.txt"));
            Map<String, Integer> frekuensi = new HashMap<>();

            String line;
            while ((line = reader.readLine()) != null) {
                // ubah ke lowercase dan hapus tanda baca
                line = line.toLowerCase().replaceAll("[^a-z0-9\\s]", "");
                String[] words = line.trim().split("\\s+");
                for (String w : words) {
                    if (!w.isEmpty()) {
                        frekuensi.put(w, frekuensi.getOrDefault(w, 0) + 1);
                    }
                }
            }
            reader.close();

            // Tulis hasil ke count.txt
            BufferedWriter writer = Files.newBufferedWriter(Paths.get("src/count.txt"));
            for (Map.Entry<String, Integer> entry : frekuensi.entrySet()) {
                writer.write(entry.getKey() + ":" + entry.getValue());
                writer.newLine();
            }
            writer.close();

            System.out.println("Proses selesai! Hasil disimpan di count.txt");

        } catch (IOException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}

