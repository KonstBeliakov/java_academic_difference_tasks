import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;

public class WordStat {
    public static void main(String[] args) throws IOException {
        Map<String, Integer> stats = new LinkedHashMap<>();

        Reader reader = new InputStreamReader(new FileInputStream(args[0]), StandardCharsets.UTF_8);

        char[] buffer = new char[8192];
        StringBuilder word = new StringBuilder();
        int n;

        while ((n = reader.read(buffer)) != -1) {
            for (int i = 0; i < n; i++) {
                char c = buffer[i];
                if (isWordChar(c)) {
                    word.append(c);
                } else {
                    flushWord(word, stats);
                }
            }
        }
        flushWord(word, stats);

        Writer writer = new OutputStreamWriter(new FileOutputStream(args[1]), StandardCharsets.UTF_8);

        for (Map.Entry<String, Integer> entry : stats.entrySet()) {
            writer.write(entry.getKey() + ' ' + Integer.toString(entry.getValue()) + '\n');
        }
        writer.flush();
        writer.close();
    }

    private static boolean isWordChar(char c) {
        return Character.isLetter(c)
                || c == '\''
                || Character.getType(c) == Character.DASH_PUNCTUATION;
    }

    private static void flushWord(StringBuilder word, Map<String, Integer> stats) {
        if (word.length() > 0){
            String key = word.toString().toLowerCase();
            stats.merge(key, 1, Integer::sum);
            word.setLength(0);
        }
    }
}