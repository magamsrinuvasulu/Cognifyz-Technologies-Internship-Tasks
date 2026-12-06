import java.net.URI;
import java.net.http.*;
import java.util.Scanner;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
public class CurrencyConverter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter Amount: ");
            double amount = sc.nextDouble();
            if (amount <= 0) {
                System.out.println("Enter a valid amount!");
                return;
            }
            System.out.print("Enter Base Currency: ");
            String from = sc.next().toUpperCase();
            System.out.print("Enter Target Currency: ");
            String to = sc.next().toUpperCase();
            String url = "https://api.frankfurter.dev/v2/rate/"
                    + from + "/" + to;
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();
            HttpResponse<String> response =
                    client.send(request,
                    HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() != 200) {
                System.out.println("Unable to fetch exchange rate!");
                return;
            }
            ObjectMapper mapper = new ObjectMapper();
            JsonNode data = mapper.readTree(response.body());
            double rate = data.get("rate").asDouble();
            double convertedAmount = amount * rate;
            System.out.println("\n----- Currency Conversion -----");
            System.out.println("Amount: " + amount + " " + from);
            System.out.println("Exchange Rate: " + rate);
            System.out.printf("Converted Amount: %.2f %s%n",
                    convertedAmount, to);
        }
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            sc.close();
        }
    }
}
