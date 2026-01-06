import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Error_Logger {

    public static void main(String[] args) {

        String log = "src/logs.txt";
        String errors = "critical_errors.txt";

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        try (
                BufferedReader read = new BufferedReader(new FileReader(log));
                BufferedWriter write = new BufferedWriter(new FileWriter(errors,true))
        ) {

            String line;

            while ((line = read.readLine()) != null) {

                if (line.contains("[ERROR]")) {
                    String time = LocalDateTime.now().format(formatter);
                    write.write(line + " | " + time);
                    write.newLine();
                    System.out.println(line);
                }
            }

            System.out.println("xetalar fayla yazıldı");

        } catch (IOException e) {
            System.out.println("xeta baş verdi: " + e.getMessage());
        }
    }
}
