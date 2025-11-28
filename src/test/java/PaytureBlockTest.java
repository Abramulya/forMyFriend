import org.junit.Assert;
import org.junit.Test;

public class PaytureBlockTest {
    // Генерируем случайные данные для теста
    String randomOrderId = TestDataGenerator.generateOrderId();
    int randomAmount = TestDataGenerator.generateRandomAmount(10000, 999999);
    String randomIp = TestDataGenerator.generateRandomIp();

    @Test
    public void testBlockRequest() {
        try {

            // Создаем запрос с данными из примера
            BlockRequest request = new BlockRequest();
            request.setKey("Merchant");
            request.setOrderId(randomOrderId);
            request.setAmount(randomAmount);
            request.setPayInfo("PAN=4111111111100031;EMonth=12;EYear=22;CardHolder=Ivan Ivanov;SecureCode=123;OrderId=dec37a39-c66a-10dd-77ef-ecee8f17b926;Amount=12367");
            request.setCustomFields("IP=" + randomIp + ";Product=Ticket");
            request.setCheque("hi");

            // Отправляем запрос
            PaytureApiService apiService = new PaytureApiService();
            String response = apiService.sendBlockRequest(request);

            // Проверяем ответ
            Assert.assertNotNull("Response should not be null", response);
            System.out.println("Response: " + response);

            // Проверяем, что ответ содержит ожидаемые данные
            Assert.assertTrue("Response should contain Success",
                    response.contains("Success"));

            // Проверяем, что ответ не содержит ErrorCode
            Assert.assertFalse("Response should not contain ErrCode",
                    response.contains("ErrCode"));

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Test failed with exception: " + e.getMessage());
        }
    }

    @Test
    public void testBlockRequestWithDublicateOrderId() {
        try {
            // Альтернативный тест с другими данными
            BlockRequest request = new BlockRequest(
                    "Merchant",
                    "dec37a39-c66a-10dd-77ef-ecee8f17b928",
                    1000,
                    "PAN=4111111111100031;EMonth=12;EYear=22;CardHolder=Ivan Ivanov;SecureCode=123;OrderId=dec37a39-c66a-10dd-77ef-ecee8f17b928;Amount=12367",
                    "IP=146.226.126.240;Product=Ticket",
                    "hi"
            );

            PaytureApiService apiService = new PaytureApiService();
            String response = apiService.sendBlockRequest(request);

            Assert.assertNotNull("Response should not be null", response);
            System.out.println("Custom test response: " + response);

            // Проверяем, что ответ содержит ожидаемые данные
            Assert.assertTrue("Response should contain ErrCode: DUPLICATE_ORDER_ID",
                    response.contains("DUPLICATE_ORDER_ID"));

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Test failed with exception: " + e.getMessage());
        }
    }
}