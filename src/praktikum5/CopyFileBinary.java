package praktikum5;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyFileBinary {
    public static void main(String[] args) {
        // Ganti path sesuai lokasi di drive D kamu
        String sumber = "D:/PRAKTIKUM SEM 3/PBO/PBO Praktikum/src/sumber.png";
        String tujuan = "D:/PRAKTIKUM SEM 3/PBO/PBO Praktikum/src/hasil_copy.png";

        try (FileInputStream input = new FileInputStream(sumber);
             FileOutputStream output = new FileOutputStream(tujuan)) {

            byte[] buffer = new byte[1024]; // buffer 1 KB
            int panjang;

            while ((panjang = input.read(buffer)) != -1) {
                output.write(buffer, 0, panjang);
            }

            System.out.println("File berhasil disalin ke: " + tujuan);
        } catch (IOException e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}
