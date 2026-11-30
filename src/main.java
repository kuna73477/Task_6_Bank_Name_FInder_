import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

private static final Path FILE_PATH = Path.of("plewibnra.txt");
private static final Charset FILE_CHARSET = Charset.forName("IBM852");

void main() {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Enter the first three digits of the bank number: ");
    String digits = scanner.nextLine().trim();

    if (!digits.matches("\\d{3}")) {
        System.out.println("Error: enter exactly three digits.");
        return;
    }

    Map<String, String> banks;
    try {
        banks = loadBanks();
    } catch (IOException e) {
        System.out.println("Could not open the file" + ": " + e.getMessage());
        return;
    }

    String bankName = banks.get(digits);
    if (bankName != null) {
        System.out.println("Your bank is: " + bankName);
    } else {
        System.out.println("No bank found with number " + digits + ".");
    }
}

private static Map<String, String> loadBanks() throws IOException {
    Map<String, String> banks = new HashMap<>();

    try (BufferedReader reader = Files.newBufferedReader(FILE_PATH, FILE_CHARSET)) {
        String line;
        while ((line = reader.readLine()) != null) {
            String[] columns = line.split("\t");
            if (columns.length < 2) {
                continue;
            }
            String bankNumber = columns[0].trim();
            String bankName = columns[1].trim();
            banks.putIfAbsent(bankNumber, bankName);
        }
    }
    return banks;
}

