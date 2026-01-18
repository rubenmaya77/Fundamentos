/* *****************************************************************************
 *  Compilation:  javac StdIn.java
 *  Execution:    java StdIn
 *  Dependencies: none
 *
 *  Reads in data of various types from standard input.
 *
 ***************************************************************************** */



import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Scanner;
import java.util.regex.Pattern;

/**
 *  The {@code StdIn} class provides static methods for reading strings
 *  and numbers from standard input.
 *  <p>
 *  See {@link In} for a version that reads from a file or URL.
 *  <p>
 *  For additional documentation, see
 *  <a href="https://algs4.cs.princeton.edu/11overview">Section 1.1</a> of
 *  <i>Algorithms, 4th Edition</i> by Robert Sedgewick and Kevin Wayne.
 *
 *  @author Robert Sedgewick
 *  @author Kevin Wayne
 */
public final class StdIn {

    private static Scanner scanner;

    private static final String CHARSET_NAME = "UTF-8";

    // assume Unicode UTF-8 encoding
    private static final Locale LOCALE = Locale.US;

    // the default token separator; we use \p{Whitespace}+ in North America
    private static final Pattern WHITESPACE_PATTERN = Pattern.compile("\\s+");

    // makes whitespace characters significant
    private static final Pattern EMPTY_PATTERN = Pattern.compile("");

    // used to read the entire input
    private static final Pattern EVERYTHING_PATTERN = Pattern.compile("\\A");

    /**
     * Initializes a scanner to read from standard input.
     */
    private StdIn() { }

    static {
        resync();
    }

    private static void resync() {
        //// It is important to close the old scanner; otherwise,
        //// NoSuchElementException in hasNextLine() can occur
        //// when run in an IDE.
        if (scanner != null) {
            scanner.close();
        }
        scanner = new Scanner(new java.io.BufferedInputStream(System.in), CHARSET_NAME);
        scanner.useLocale(LOCALE);
    }

   /**
     * Returns true if standard input is empty (except possibly whitespace).
     * @return true if standard input is empty (except possibly whitespace);
     *         false otherwise
     */
    public static boolean isEmpty() {
        return !scanner.hasNext();
    }

   /**
     * Returns true if standard input has a next line.
     * @return true if standard input has a next line;
     *         false otherwise
     */
    public static boolean hasNextLine() {
        return scanner.hasNextLine();
    }

    /**
     * Returns true if standard input has more token.
     * @return true if standard input has more token;
     *         false otherwise
     * @deprecated Replaced by {@link #hasNext()}
     */
    @Deprecated
    public static boolean hasNextChar() {
        scanner.useDelimiter(EMPTY_PATTERN);
        boolean result = scanner.hasNext();
        scanner.useDelimiter(WHITESPACE_PATTERN);
        return result;
    }


   /**
     * Reads and returns the next line from standard input.
     * @return the next line from standard input; {@code null} if no such line
     */
    public static String readLine() {
        String line;
        try {
            line = scanner.nextLine();
        }
        catch (NoSuchElementException e) {
            line = null;
        }
        return line;
    }

    /**
     * Reads and returns the next character from standard input.
     * @return the next character from standard input
     */
    public static char readChar() {
        scanner.useDelimiter(EMPTY_PATTERN);
        String ch = scanner.next();
        assert ch.length() == 1 : "Internal (StdIn) error: readChar() read more than one character!";
        scanner.useDelimiter(WHITESPACE_PATTERN);
        return ch.charAt(0);
    }

   /**
     * Reads and returns the next string from standard input.
     * @return the next string from standard input
     */
    public static String readString() {
        return scanner.next();
    }

   /**
     * Reads and returns the next short from standard input.
     * @return the next short from standard input
     * @throws InputMismatchException if the next token cannot be parsed as a short
     */
    public static short readShort() {
        return scanner.nextShort();
    }

   /**
     * Reads and returns the next int from standard input.
     * @return the next int from standard input
     * @throws InputMismatchException if the next token cannot be parsed as an int
     */
    public static int readInt() {
        return scanner.nextInt();
    }

   /**
     * Reads and returns the next long from standard input.
     * @return the next long from standard input
     * @throws InputMismatchException if the next token cannot be parsed as a long
     */
    public static long readLong() {
        return scanner.nextLong();
    }

   /**
     * Reads and returns the next float from standard input.
     * @return the next float from standard input
     * @throws InputMismatchException if the next token cannot be parsed as a float
     */
    public static float readFloat() {
        return scanner.nextFloat();
    }

   /**
     * Reads and returns the next double from standard input.
     * @return the next double from standard input
     * @throws InputMismatchException if the next token cannot be parsed as a double
     */
    public static double readDouble() {
        return scanner.nextDouble();
    }

   /**
     * Reads and returns the next boolean from standard input.
     * @return the next boolean from standard input
     * @throws InputMismatchException if the next token cannot be parsed as a boolean
     */
    public static boolean readBoolean() {
        return scanner.nextBoolean();
    }

   /**
     * Reads and returns the next byte from standard input.
     * @return the next byte from standard input
     * @throws InputMismatchException if the next token cannot be parsed as a byte
     */
    public static byte readByte() {
        return scanner.nextByte();
    }

    /**
     * Reads all remaining tokens from standard input and returns them as an array of strings.
     * @return all remaining tokens from standard input, as an array of strings
     * @deprecated Replaced by {@link #readAllStrings()}
     */
    @Deprecated
    public static String[] readStrings() {
        return readAllStrings();
    }

    /**
     * Reads all remaining tokens from standard input and returns them as an array of strings.
     * @return all remaining tokens from standard input, as an array of strings
     */
    public static String[] readAllStrings() {
        // we use Locale.US because of https://docs.oracle.com/javase/7/docs/api/java/util/Scanner#nextDouble()
        // and https://stackoverflow.com/questions/50231575/what-is-the-reason-of-the-difference-in-scanner-behaviour-between-jdk8-and-jdk10
        String[] tokens = scanner.useLocale(LOCALE).tokens().toArray(String[]::new);
        return tokens;
    }

    /**
     * Reads all remaining lines from standard input and returns them as an array of strings.
     * @return all remaining lines from standard input, as an array of strings
     */
    public static String[] readAllLines() {
        ArrayList<String> lines = new ArrayList<>();
        while (hasNextLine()) {
            lines.add(readLine());
        }
        return lines.toArray(new String[0]);
    }

    /**
     * Reads all remaining text from standard input.
     * @return all remaining text from standard input, as a string
     */
    public static String readAll() {
        if (!scanner.hasNextLine())
            return "";
        String result = scanner.useDelimiter(EVERYTHING_PATTERN).next();
        // not that important to reset delimeter, since now that readAll() takes all we are done
        scanner.useDelimiter(WHITESPACE_PATTERN); // but let's still do it
        return result;
    }

    /**
     * Reads all remaining tokens from standard input, parses them as integers, and returns
     * them as an array of integers.
     * @return all remaining tokens from standard input, parsed as integers
     * @throws InputMismatchException if any token cannot be parsed as an int
     */
    public static int[] readAllInts() {
        String[] fields = readAllStrings();
        int[] vals = new int[fields.length];
        for (int i = 0; i < fields.length; i++)
            vals[i] = Integer.parseInt(fields[i]);
        return vals;
    }

    /**
     * Reads all remaining tokens from standard input, parses them as longs, and returns
     * them as an array of longs.
     * @return all remaining tokens from standard input, parsed as longs
     * @throws InputMismatchException if any token cannot be parsed as a long
     */
    public static long[] readAllLongs() {
        String[] fields = readAllStrings();
        long[] vals = new long[fields.length];
        for (int i = 0; i < fields.length; i++)
            vals[i] = Long.parseLong(fields[i]);
        return vals;
    }

    /**
     * Reads all remaining tokens from standard input, parses them as doubles, and returns
     * them as an array of doubles.
     * @return all remaining tokens from standard input, parsed as doubles
     * @throws InputMismatchException if any token cannot be parsed as a double
     */
    public static double[] readAllDoubles() {
        String[] fields = readAllStrings();
        double[] vals = new double[fields.length];
        for (int i = 0; i < fields.length; i++)
            vals[i] = Double.parseDouble(fields[i]);
        return vals;
    }
}
