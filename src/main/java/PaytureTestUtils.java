import java.util.HashMap;
import java.util.Map;

public class PaytureTestUtils {

    public static Map<String, String> parseCustomFields(String customFields) {
        Map<String, String> fields = new HashMap<>();
        if (customFields != null && !customFields.isEmpty()) {
            String[] pairs = customFields.split(";");
            for (String pair : pairs) {
                String[] keyValue = pair.split("=");
                if (keyValue.length == 2) {
                    fields.put(keyValue[0].trim(), keyValue[1].trim());
                }
            }
        }
        return fields;
    }

    public static boolean validateResponse(BlockResponse response) {
        if (response == null) {
            return false;
        }

        // Проверяем обязательные поля
        if (response.getSuccess() == null) {
            return false;
        }

        // Дополнительные проверки в зависимости от бизнес-логики
        return true;
    }
}