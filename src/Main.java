import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Path soubor = Path.of("data", "studenti_1000.csv");
        Path vystoup = Path.of("data", "studenti_1000_oprava.csv");

        /*try (BufferedReader reader = Files.newBufferedReader(soubor);
             BufferedWriter bw = Files.newBufferedWriter(vystoup)) {
            String line;


            while ((line = reader.readLine()) != null) {
                line = line.replace("-", " ");
                line = line.replace("/", ".");


                System.out.println(line);
            }

        */
        try (BufferedReader br = Files.newBufferedReader(soubor);
             BufferedWriter bw = Files.newBufferedWriter(vystoup)) {

            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue; // přeskočí prázdné řádky

                String[] data = line.split(",", -1); // zachovat prázdné sloupce

                // Oprava telefonu
               line = line.replace("-", " ");

                // Oprava datumu
                if (data.length > 1 && data[1] != null) {
                    String[] d = data[1].split("\\.");
                    if (d.length == 3) {
                        int den, mesic;
                        if (d[0].length() == 4) { // yyyy.mm.dd → d.m.yyyy
                            den = Integer.parseInt(d[2]);
                            mesic = Integer.parseInt(d[1]);
                            data[1] = den + "." + mesic + "." + d[0];
                        } else { // obrácený formát → d.m.yyyy
                            den = Integer.parseInt(d[1]);
                            mesic = Integer.parseInt(d[0]);
                            data[1] = den + "." + mesic + "." + d[2];
                        }
                    }
                }

                // Zapsat opravený řádek
                bw.write(String.join(",", data));
                bw.newLine();
            }
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }




    }
}