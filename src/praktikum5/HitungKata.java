
package praktikum5;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class HitungKata {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Masukkan satu baris teks: ");
        String teks = br.readLine();

        // Pisahkan kata berdasarkan spasi
        String[] kata = teks.trim().split("\\s+");

        int jumlahKata = (teks.trim().isEmpty()) ? 0 : kata.length;

        System.out.println("Jumlah kata: " + jumlahKata);
    }
}
