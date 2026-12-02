import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class OrderFileStore {
    private static final Path FILE_PATH = Path.of("orders.txt");

    public static void writeOrders(List<Order> orders) throws IOException {
        try (BufferedWriter writer = Files.newBufferedWriter(
                FILE_PATH, StandardCharsets.UTF_8)) {

            for (Order order : orders) {
                String line = order.getId() + "|"
                        + order.getCustomer().getId() + "|"
                        + order.getProduct().getId() + "|"
                        + order.getQuantity();

                writer.write(line);
                writer.newLine();
            }
        }
    }

    public static List<String> readOrders() throws IOException {
        List<String> lines = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(
                FILE_PATH, StandardCharsets.UTF_8)) {

            String line;
            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }
        }

        return lines;
    }
}
