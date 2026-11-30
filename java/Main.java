
import java.io.Reader;
import java.net.URI;
import java.net.URLEncoder;
import java.net.http.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.Duration;
import java.util.Properties;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

public class Main {

    public static void main(String[] args) throws Exception {

        // 1. Cargar configuracion
        Properties config = new Properties();

        try (Reader reader = Files.newBufferedReader(
                Path.of(".env"))) {
            config.load(reader);
        }

        String baseUrl = config.getProperty("SF_BASE_URL");
        String clientId = config.getProperty("SF_CLIENT_ID");
        String clientSecret = config.getProperty("SF_CLIENT_SECRET");
        String version = config.getProperty("SF_API_VERSION", "v65.0");

        HttpClient client = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(30))
                .build();

        // 2. Autenticacion OAuth 2.0
        String body = "grant_type=client_credentials"
                + "&client_id=" + encode(clientId)
                + "&client_secret=" + encode(clientSecret);

        HttpRequest authRequest = HttpRequest.newBuilder()
                .uri(URI.create(baseUrl + "/services/oauth2/token"))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .timeout(Duration.ofSeconds(30))
                .POST(HttpRequest.BodyPublishers.ofString(body))
                .build();

        HttpResponse<String> authResponse = client.send(
                authRequest, HttpResponse.BodyHandlers.ofString());

        if (authResponse.statusCode() != 200) {
            throw new RuntimeException(
                    "Error OAuth: " + authResponse.statusCode());
        }

        JsonObject session = JsonParser
                .parseString(authResponse.body())
                .getAsJsonObject();

        String token = session.get("access_token").getAsString();
        String instanceUrl = session.get("instance_url").getAsString();

        System.out.println("Autenticacion exitosa");

        // 3. Ejecutar consulta SOQL
        String soql = "SELECT Id, Name FROM Account LIMIT 5";

        HttpRequest queryRequest = HttpRequest.newBuilder()
                .uri(URI.create(instanceUrl + "/services/data/"
                        + version + "/query?q=" + encode(soql)))
                .header("Authorization", "Bearer " + token)
                .header("Accept", "application/json")
                .timeout(Duration.ofSeconds(30))
                .GET()
                .build();

        HttpResponse<String> queryResponse = client.send(
                queryRequest, HttpResponse.BodyHandlers.ofString());

        if (queryResponse.statusCode() != 200) {
            throw new RuntimeException(
                    "Error SOQL: " + queryResponse.statusCode());
        }

        JsonObject result = JsonParser
                .parseString(queryResponse.body())
                .getAsJsonObject();

        System.out.println("Consulta exitosa: "
                + result.get("totalSize").getAsInt()
                + " registros");
    }

    private static String encode(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }
}
