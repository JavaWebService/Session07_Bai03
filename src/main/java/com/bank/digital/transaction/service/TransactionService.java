package com.bank.digital.transaction.service;

import com.bank.digital.transaction.annotation.RequiresOTP;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    @RequiresOTP
    public String withdraw(double amount, String otp) {
        return "Rút tiền thành công: " + amount;
    }

    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {
        return "Chuyển khoản thành công " + amount + " đến " + toUser;
    }

    public String getBalance() {
        return "Số dư hiện tại: 10,000,000 VND";
    }
}