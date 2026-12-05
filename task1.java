import java.io.*;
import java.util.Scanner;

public class TrianglePerimeter {

    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        BufferedReader reader = null;
        int attempts = 0;
        final int MAX_ATTEMPTS = 3;

        while (attempts < MAX_ATTEMPTS) {
            System.out.print("Enter file name: ");
            String fileName = console.nextLine();
            attempts++;

            File file = new File(fileName);

            if (file.exists() && file.isFile()) {
                try {
                    reader = new BufferedReader(new FileReader(file));
                    break;
                } catch (IOException e) {
                    System.out.println("Could not open file: " + e.getMessage()
                            + " (attempt " + attempts + " of " + MAX_ATTEMPTS + ")");
                }
            } else {
                System.out.println("File does not exist. Attempt "
                        + attempts + " of " + MAX_ATTEMPTS);
            }
        }

        if (reader == null) {
            System.out.println("Too many failed attempts. Exiting.");
            System.exit(1);
        }

        double a, b, c;
        try {
            String line = reader.readLine();
            if (line == null) {
                throw new IOException("File is empty.");
            }

            String[] parts = line.trim().split("\\s+");
            if (parts.length != 3) {
                throw new IOException("File must contain exactly three numbers.");
            }

            a = Double.parseDouble(parts[0]);
            b = Double.parseDouble(parts[1]);
            c = Double.parseDouble(parts[2]);

            if (a <= 0 || b <= 0 || c <= 0) {
                throw new IOException("Triangle sides must be positive numbers.");
            }
            if (a + b <= c || a + c <= b || b + c <= a) {
                throw new IOException("The three sides do not form a valid triangle.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: File contains non-numeric data.");
            System.exit(1);
            return;
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            System.exit(1);
            return;
        } finally {
            try {
                if (reader != null) reader.close();
            } catch (IOException ignored) {
            }
        }

        double perimeter = a + b + c;
        System.out.printf("Triangle sides: a=%.2f, b=%.2f, c=%.2f%n", a, b, c);
        System.out.printf("Perimeter = %.2f%n", perimeter);

        console.close();
    }
}
