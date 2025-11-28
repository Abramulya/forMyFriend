import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class BlockResponse {
    @JsonProperty("Success")
    private Boolean success;

    @JsonProperty("ErrCode")
    private String errCode;

    @JsonProperty("Amount")
    private Integer amount;

    @JsonProperty("OrderId")
    private String orderId;

    // Конструкторы
    public BlockResponse() {}

    // Геттеры и сеттеры
    public Boolean getSuccess() { return success; }
    public void setSuccess(Boolean success) { this.success = success; }

    public String getErrCode() { return errCode; }
    public void setErrCode(String errCode) { this.errCode = errCode; }

    public Integer getAmount() { return amount; }
    public void setAmount(Integer amount) { this.amount = amount; }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
}