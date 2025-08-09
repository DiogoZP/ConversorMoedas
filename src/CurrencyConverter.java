import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class CurrencyConverter {
    private static final String API_URL = "https://v6.exchangerate-api.com/v6/" + System.getenv("API_KEY") + "/pair/";
    private final HttpClient client = HttpClient.newHttpClient();

    public double converter(String from, String to, double amount) {
        try {
            String url = API_URL + from + "/" + to + "/" + amount;

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            JsonObject json = JsonParser.parseString(response.body()).getAsJsonObject();
            return json.get("conversion_result").getAsDouble();
        } catch (Exception e) {
            System.out.println("Erro ao buscar cotação: " + e.getMessage());
            return 0;
        }
    }
}

