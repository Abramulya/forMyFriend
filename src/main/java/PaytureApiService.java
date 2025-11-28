import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class PaytureApiService {

    private static final String API_URL = "https://sandbox3.payture.com/api/Block";

    public String sendBlockRequest(BlockRequest request) throws Exception {
        HttpClient httpClient = HttpClient.newHttpClient();

        String requestBody = buildFormUrlEncodedBody(request);

        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(API_URL))
                .header("Content-Type", "application/x-www-form-urlencoded")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> response = httpClient.send(
                httpRequest,
                HttpResponse.BodyHandlers.ofString()
        );

        return response.body();
    }

    private String buildFormUrlEncodedBody(BlockRequest request) {
        List<String> parameters = new ArrayList<>();

        if (request.getKey() != null) {
            parameters.add("Key=" + encodeValue(request.getKey()));
        }
        if (request.getOrderId() != null) {
            parameters.add("OrderId=" + encodeValue(request.getOrderId()));
        }
        if (request.getAmount() != null) {
            parameters.add("Amount=" + encodeValue(request.getAmount().toString()));
        }
        if (request.getPayInfo() != null) {
            parameters.add("PayInfo=" + encodeValue(request.getPayInfo()));
        }
        if (request.getCustomFields() != null) {
            parameters.add("CustomFields=" + encodeValue(request.getCustomFields()));
        }
        if (request.getCheque() != null) {
            parameters.add("Cheque=" + encodeValue(request.getCheque()));
        }

        return String.join("&", parameters);
    }

    private String encodeValue(String value) {
        return URLEncoder.encode(value, StandardCharsets.UTF_8);
    }
}