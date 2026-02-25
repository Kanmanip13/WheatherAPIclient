import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class WeatherAPIClient {

    public static void main(String[] args) {

        try {
            String apiUrl = "https://api.open-meteo.com/v1/forecast?latitude=13.08&longitude=80.27&current_weather=true";

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(apiUrl))
                    .GET()
                    .build();

            HttpResponse<String> response =
                    client.send(request, HttpResponse.BodyHandlers.ofString());

            System.out.println("Response Code: " + response.statusCode());

            String json = response.body();

            // Simple manual extraction (no external library)
            String temperature = json.split("\"temperature\":")[1].split(",")[0];
            String windspeed = json.split("\"windspeed\":")[1].split(",")[0];
            String time = json.split("\"time\":\"")[1].split("\"")[0];

            System.out.println("\n--- Weather Details ---");
            System.out.println("Time        : " + time);
            System.out.println("Temperature : " + temperature + " °C");
            System.out.println("Wind Speed  : " + windspeed + " km/h");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}