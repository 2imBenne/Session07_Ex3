package com.session07_bai3.service;

import com.session07_bai3.annotation.RequiresOTP;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    @RequiresOTP
    public String withdraw(double amount, String otp) {
        return "Rút tiền " + amount + " thành công.";
    }

    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {
        return "Chuyển khoản " + amount + " đến " + toUser + " thành công.";
    }

    public String getBalance() {
        return "Số dư hiện tại: 10,000,000 VND.";
    }
}
