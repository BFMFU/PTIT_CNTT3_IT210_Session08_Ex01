# Phân Tích Lỗi Hệ Thống E-commerce - Cập Nhật Địa Chỉ Giao Hàng

## 1. Lỗi #1: Khoảng trắng (whitespace) lọt vào Database

### Nguyên Nhân:
Ở file `AddressDto.java`, các field `receiverName` và `detailedAddress` **không sử dụng bất kỳ constraint nào** để loại bỏ khoảng trắng thừa hoặc kiểm tra chuỗi trống sau khi trim():

```java
@NotNull(message = "Tên người nhận không được thiếu")
private String receiverName;  // Chỉ kiểm tra NULL, KHÔNG trim khoảng trắng

@NotNull(message = "Địa chỉ chi tiết không được thiếu")
private String detailedAddress;  // Chỉ kiểm tra NULL, KHÔNG trim khoảng trắng
```

### Vấn Đề:
- `@NotNull` chỉ kiểm tra giá trị có phải `null` hay không
- Một chuỗi chứa **chỉ khoảng trắng** (`"   "`) vẫn được coi là **"NOT NULL"**
- Frontend có thể không trim, và backend cũng không validate → dữ liệu xấu lưu vào DB
- Bưu tá nhận được nhãn dán có địa chỉ trắng tinh → không thể giao hàng

### Giải Pháp:
Sử dụng `@NotBlank` thay vì `@NotNull`:
- `@NotBlank`: Kiểm tra rằng chuỗi **không phải null** VÀ **không phải chỉ chứa whitespace**
- Tự động trim() và loại bỏ khoảng trắng thừa

---

## 2. Lỗi #2: Request từ Postman gây lỗi 500 Internal Server Error

### Nguyên Nhân:
File `UserController.java` **không có annotation `@Validated`**, dẫn đến:

```java
@RestController
@RequestMapping("/api/address")
public class UserController {  // Thiếu @Validated
    
    @PostMapping("/update")
    public ResponseEntity<String> updateAddress(@RequestBody AddressDto addressDto) {
        // Validation chỉ xảy ra ở Frontend
        // Khi request từ Postman không validate → lỗi 500
    }
}
```

### Vấn Đề:
1. **Không có `@Validated` trên Controller**: Validation constraints chỉ là "gợi ý", không bắt buộc thực thi
2. **Không có `@Valid` trên parameter**: Spring không biết phải validate object này
3. **Không có Global Exception Handler**: Khi lỗi xảy ra, Spring ném `ConstraintViolationException` hoặc `MethodArgumentNotValidException` → HTTP 500 thay vì 400 Bad Request
4. **Hacker bypass Frontend**: Dùng Postman gửi request với dữ liệu không hợp lệ trực tiếp → Backend không validate → Lỗi 500

### Giải Pháp:
- Thêm `@Validated` trên **class Controller**
- Thêm `@Valid` trên **method parameter** để bắt buộc validation
- Thêm `@BindingResult` hoặc Global Exception Handler để xử lý lỗi validation gracefully
- Trả về HTTP 400 Bad Request với thông báo lỗi chi tiết thay vì 500

---

## 3. Tóm Tắt

| Vấn Đề | Nguyên Nhân | Giải Pháp |
|--------|-----------|---------|
| **Whitespace vào DB** | `@NotNull` không trim, không kiểm tra blank | Dùng `@NotBlank` |
| **Postman gây 500 Error** | Không `@Validated` + `@Valid` + Exception Handler | Thêm validation decorator + Global Exception Handler |

---

## 4. Chuẩn Tuân Theo
- **JSR 380 Bean Validation** (Jakarta Validation 4.0)
- **Spring Validation Framework** (Spring 7.0.6)
- **RESTful API Best Practice** (HTTP Status Codes)
