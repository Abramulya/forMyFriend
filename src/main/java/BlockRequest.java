import com.fasterxml.jackson.annotation.JsonProperty;

public class BlockRequest {
    @JsonProperty("Key")
    private String key;

    @JsonProperty("OrderId")
    private String orderId;

    @JsonProperty("Amount")
    private Integer amount;

    @JsonProperty("PayInfo")
    private String payInfo;

    @JsonProperty("CustomFields")
    private String customFields;

    @JsonProperty("Cheque")
    private String cheque;

    // Конструкторы
    public BlockRequest() {}

    public BlockRequest(String key, String orderId, Integer amount, String payInfo,
                        String customFields, String cheque) {
        this.key = key;
        this.orderId = orderId;
        this.amount = amount;
        this.payInfo = payInfo;
        this.customFields = customFields;
        this.cheque = cheque;
    }

    // Геттеры и сеттеры
    public String getKey() { return key; }
    public void setKey(String key) { this.key = key; }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public Integer getAmount() { return amount; }
    public void setAmount(Integer amount) { this.amount = amount; }

    public String getPayInfo() { return payInfo; }
    public void setPayInfo(String payInfo) { this.payInfo = payInfo; }

    public String getCustomFields() { return customFields; }
    public void setCustomFields(String customFields) { this.customFields = customFields; }

    public String getCheque() { return cheque; }
    public void setCheque(String cheque) { this.cheque = cheque; }
}