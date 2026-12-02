import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;


public class WordStat {
    public static void main(final String[] args) {
        final Map<String, Integer> stats = new LinkedHashMap<>();
        try (Scanner in = new Scanner(Files.newBufferedReader(Path.of(args[0]), StandardCharsets.UTF_8))) {
            while (in.hasNextWord()) {
                final String word = in.nextWord();
                stats.merge(word, 1, Integer::sum);
            }
        } catch (final IOException e) {
            System.err.println("Ошибка чтения файла '" + args[0] + "': " + e.getMessage());
            return;
        }
        try (BufferedWriter out = Files.newBufferedWriter(Path.of(args[1]), StandardCharsets.UTF_8)) {
            for (final Map.Entry<String, Integer> entry : stats.entrySet()) {
                out.write(entry.getKey() + " " + entry.getValue());
                out.newLine();
            }
        } catch (final IOException e) {
            System.err.println("Ошибка записи файла '" + args[1] + "': " + e.getMessage());
        }
    }
}