import java.security.SecureRandom;

public class TestDataGenerator {

    private static final String ALPHANUMERIC = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final SecureRandom random = new SecureRandom();

    // Генерация OrderId (12 случайных символов)
    public static String generateOrderId() {
        return "dec37a39-c66a-10dd-77ef-" + generateRandomString(12);
    }

    // Генерация случайного числа для Amount
    public static int generateRandomAmount(int min, int max) {
        return random.nextInt(max - min + 1) + min;
    }

    // Генерация IP адреса
    public static String generateRandomIp() {
        return random.nextInt(256) + "." + random.nextInt(256) + "." +
                random.nextInt(256) + "." + random.nextInt(256);
    }

    private static String generateRandomString(int length) {
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(ALPHANUMERIC.length());
            sb.append(ALPHANUMERIC.charAt(index));
        }
        return sb.toString();
    }
}