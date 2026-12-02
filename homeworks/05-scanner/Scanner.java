import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.function.IntPredicate;
import java.io.Closeable;


public class Scanner implements Closeable{
    private static final int BUFFER_SIZE = 8192;

    private final Reader reader;
    private final char[] buffer = new char[BUFFER_SIZE];
    private int pos;
    private int size;
    private boolean eof;

    public Scanner(final Reader reader) {
        this.reader = reader;
    }

    private boolean refill() throws IOException {
        if (eof) {
            return false;
        }
        size = reader.read(buffer, 0, buffer.length);
        pos = 0;
        if (size <= 0) {
            eof = true;
            size = 0;
            return false;
        }
        return true;
    }

    private int nextChar() throws IOException {
        while (pos >= size) {
            if (!refill()) {
                return -1;
            }
        }
        return buffer[pos++];
    }

    public boolean hasNext(final IntPredicate isTokenChar) throws IOException {
        int c;
        do {
            c = nextChar();
        } while (c != -1 && !isTokenChar.test(c));
        if (c == -1) {
            return false;
        }
        pos--;
        return true;
    }

    private String nextToken(final IntPredicate isTokenChar) throws IOException {
        final StringBuilder token = new StringBuilder();
        int c;
        while ((c = nextChar()) != -1 && isTokenChar.test(c)) {
            token.append((char) c);
        }
        return token.toString();
    }

    private static boolean isNumberChar(final int c) {
        return c == '+' || c == '-' || Character.getType(c) == Character.DECIMAL_DIGIT_NUMBER;
    }

    public boolean hasNextInt() throws IOException {
        return hasNext(Scanner::isNumberChar);
    }

    public int nextInt() throws IOException {
        return Integer.parseInt(nextToken(Scanner::isNumberChar));
    }

    private static boolean isWordChar(final int c) {
        return c == '\'' || Character.isLetter(c) || Character.getType(c) == Character.DASH_PUNCTUATION;
    }

    public boolean hasNextWord() throws IOException {
        return hasNext(Scanner::isWordChar);
    }

    public String nextWord() throws IOException {
        return nextToken(Scanner::isWordChar).toLowerCase();
    }

    public String nextLine() throws IOException {
        if (pos >= size && !refill()) {
            return null;
        }
        final StringBuilder line = new StringBuilder();
        int c;
        while ((c = nextChar()) != -1 && c != '\n') {
            if (c != '\r') {
                line.append((char) c);
            }
        }
        return line.toString();
    }

    @Override
    public void close() throws IOException {
        reader.close();
    }
}