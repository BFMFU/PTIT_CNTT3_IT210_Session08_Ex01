// File: UserController.java
package app.product.session08.controller;

import app.product.session08.model.dto.AddressDto;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Controller xử lý cập nhật địa chỉ giao hàng
 * Tuân thủ JSR 380 Bean Validation
 */
@RestController
@RequestMapping("/api/address")
public class UserController {

    /**
     * Cập nhật địa chỉ giao hàng
     * @param addressDto DTO chứa thông tin địa chỉ (được validate)
     * @param bindingResult Kết quả validation
     * @return ResponseEntity với HTTP status và thông báo
     */
    @PostMapping("/update")
    public ResponseEntity<Map<String, Object>> updateAddress(
            @Valid @RequestBody AddressDto addressDto,
            BindingResult bindingResult) {

        Map<String, Object> response = new HashMap<>();

        // Kiểm tra nếu có lỗi validation
        if (bindingResult.hasErrors()) {
            // Thu thập tất cả lỗi validation
            String errorMessage = bindingResult.getFieldErrors()
                    .stream()
                    .map(error -> error.getField() + ": " + error.getDefaultMessage())
                    .collect(Collectors.joining("; "));

            response.put("status", "error");
            response.put("message", "Dữ liệu không hợp lệ");
            response.put("details", errorMessage);

            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(response);
        }

        // Nếu validation thành công
        try {
            // TODO: Thực hiện logic cập nhật vào database
            // addressService.updateAddress(addressDto);
            
            response.put("status", "success");
            response.put("message", "Cập nhật địa chỉ thành công");
            response.put("data", addressDto);

            return ResponseEntity
                    .status(HttpStatus.OK)
                    .body(response);

        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", "Lỗi khi cập nhật địa chỉ");
            response.put("details", e.getMessage());

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(response);
        }
    }
}
