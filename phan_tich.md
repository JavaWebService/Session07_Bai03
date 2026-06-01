# PHÂN TÍCH BÀI 3 - BẢO MẬT ĐỘNG BẰNG CUSTOM ANNOTATION

## 1. Bối cảnh

Ứng dụng Fintech có nhiều loại giao dịch như:

- Rút tiền
- Chuyển khoản
- Xem số dư

Trong đó, các giao dịch nhạy cảm như rút tiền và chuyển khoản bắt buộc phải xác thực OTP. Giao dịch xem số dư không cần OTP để người dùng thao tác nhanh hơn.

## 2. Input / Output

### Input

Các hàm giao dịch nhận dữ liệu đầu vào như sau:

- withdraw(double amount, String otp)
    - amount: số tiền cần rút
    - otp: mã xác thực OTP

- transfer(String toUser, double amount, String otp)
    - toUser: người nhận tiền
    - amount: số tiền chuyển
    - otp: mã xác thực OTP

- getBalance()
    - Không cần OTP

### Output

- Nếu OTP đúng:
    - withdraw trả về: "Rút tiền thành công"
    - transfer trả về: "Chuyển khoản thành công"

- Nếu OTP sai:
    - Hệ thống ném lỗi, không cho method gốc tiếp tục chạy.

- Nếu OTP rỗng hoặc null:
    - Hệ thống ném lỗi báo OTP không được để trống.

- Nếu là getBalance:
    - Không cần OTP, method chạy bình thường.

## 3. Vấn đề của cách viết cũ

Code cũ viết logic kiểm tra OTP trực tiếp trong từng method:

```java
if (!verifyOtp(otp)) {
    return "Rút tiền thất bại: Sai OTP";
}   