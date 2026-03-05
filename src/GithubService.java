import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class GithubService {
    public static String fetchEvents(String username) {
        try {
            HttpClient client = HttpClient.newHttpClient();
            String url = "https://api.github.com/users/" + username + "/events";
            HttpRequest request = HttpRequest
                    .newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();
            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString());
            String json = response.body();
            return json;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
