import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;


public class Reverse {
    public static void main(final String[] args) {
        try (
            Scanner in = new Scanner(new InputStreamReader(System.in, StandardCharsets.UTF_8));
            BufferedWriter out = new BufferedWriter(new OutputStreamWriter(System.out, StandardCharsets.UTF_8))
        ) {
            final List<List<Integer>> lines = new ArrayList<>();
            String line;
            while ((line = in.nextLine()) != null) {
                final List<Integer> numbers = new ArrayList<>();
                try (Scanner lineScanner = new Scanner(new StringReader(line))) {
                    while (lineScanner.hasNextInt()) {
                        numbers.add(lineScanner.nextInt());
                    }
                }
                lines.add(numbers);
            }
            for (int i = lines.size() - 1; i >= 0; i--) {
                final List<Integer> numbers = lines.get(i);
                for (int j = numbers.size() - 1; j >= 0; j--) {
                    if (j != numbers.size() - 1) {
                        out.write(' ');
                    }
                    out.write(Integer.toString(numbers.get(j)));
                }
                out.newLine();
            }
        } catch (final IOException e) {
            System.err.println("IOException: " + e.getMessage());
        } catch (final NumberFormatException e) {
            System.err.println("NumberFormatException: " + e.getMessage());
        }
    }
}