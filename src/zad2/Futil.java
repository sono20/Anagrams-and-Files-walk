package zad2;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.stream.Stream;

public class Futil {

    public static void processDir(String dirName, String resultFileName) {
        Path sourceDir = Paths.get(dirName);
        Path resultFile = Paths.get(resultFileName);
        Charset cp1250 = Charset.forName("Cp1250");
        Charset utf8 = Charset.forName("UTF-8");

        try {
            Files.deleteIfExists(resultFile);

            try (Stream<Path> paths = Files.walk(sourceDir)) {
                paths
                        .filter(Files::isRegularFile)
                        .filter(path -> path.toString().endsWith(".txt"))
                        .flatMap(path -> {
                            try {
                                return Files.lines(path, cp1250);
                            } catch (IOException e) {
                                return Stream.empty();
                            }
                        })
                        .forEach(line -> {
                            try {
                                Files.write(resultFile,
                                        (line + System.lineSeparator()).getBytes(utf8),
                                        StandardOpenOption.CREATE,
                                        StandardOpenOption.APPEND);
                            } catch (IOException e) {
                                System.err.println("Błąd zapisu: " + e.getMessage());
                            }
                        });
            }

        } catch (IOException e) {
            System.err.println("Błąd zapisu: " + e.getMessage());
        }
    }
}