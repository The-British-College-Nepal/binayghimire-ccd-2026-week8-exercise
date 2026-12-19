import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class RestApiClient {

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        String defaultBase = "http://localhost:5000";

        System.out.print("Enter service base URL (press Enter for " + defaultBase + "): ");
        String input = scanner.nextLine().trim();
        String baseUrl = input.isEmpty() ? defaultBase : input.replaceAll("/+$", "");

        System.out.print("Enter operation (add/subtract/multiply/divide/power): ");
        String op = scanner.nextLine().trim().toLowerCase();

        System.out.print("Enter number a: ");
        double a = Double.parseDouble(scanner.nextLine().trim());

        System.out.print("Enter number b: ");
        double b = Double.parseDouble(scanner.nextLine().trim());

        HttpClient client = HttpClient.newHttpClient();
        String jsonBody = String.format("{\"operation\":\"%s\",\"a\":%s,\"b\":%s}", op, a, b);

        HttpRequest postReq = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/api/calculate"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                .build();

        HttpResponse<String> postResp = client.send(postReq, HttpResponse.BodyHandlers.ofString());
        System.out.println("\nPOST /api/calculate [" + postResp.statusCode() + "] -> " + postResp.body());

        HttpRequest histReq = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/api/history"))
                .GET()
                .build();

        HttpResponse<String> histResp = client.send(histReq, HttpResponse.BodyHandlers.ofString());
        System.out.println("GET  /api/history   [" + histResp.statusCode() + "] -> " + histResp.body());
    }
}
