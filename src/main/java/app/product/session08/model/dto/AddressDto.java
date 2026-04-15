// File: AddressDto.java
package app.product.session08.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO cho thông tin địa chỉ giao hàng
 * Tuân thủ JSR 380 Bean Validation
 */
public class AddressDto {

    @NotBlank(message = "Tên người nhận không được để trống")
    @Size(min = 2, max = 100, message = "Tên người nhận phải từ 2 đến 100 ký tự")
    private String receiverName;

    @NotBlank(message = "Địa chỉ chi tiết không được để trống")
    @Size(min = 5, max = 500, message = "Địa chỉ chi tiết phải từ 5 đến 500 ký tự")
    private String detailedAddress;

    // Constructors
    public AddressDto() {
    }

    public AddressDto(String receiverName, String detailedAddress) {
        this.receiverName = receiverName;
        this.detailedAddress = detailedAddress;
    }

    // Getters and Setters
    public String getReceiverName() {
        return receiverName;
    }

    public void setReceiverName(String receiverName) {
        this.receiverName = receiverName;
    }

    public String getDetailedAddress() {
        return detailedAddress;
    }

    public void setDetailedAddress(String detailedAddress) {
        this.detailedAddress = detailedAddress;
    }

    @Override
    public String toString() {
        return "AddressDto{" +
                "receiverName='" + receiverName + '\'' +
                ", detailedAddress='" + detailedAddress + '\'' +
                '}';
    }
}
