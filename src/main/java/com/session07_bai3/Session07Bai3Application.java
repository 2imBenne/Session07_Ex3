package com.session07_bai3;

import com.session07_bai3.service.TransactionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Session07Bai3Application {

    public static void main(String[] args) {
        SpringApplication.run(Session07Bai3Application.class, args);
    }

    @Bean
    public CommandLineRunner demo(TransactionService transactionService) {
        return args -> {
            System.out.println("=== Demo Bảo mật động bằng Custom Annotation ===");
            System.out.println();

            System.out.println("1. Xem số dư (không cần OTP):");
            System.out.println("   >> " + transactionService.getBalance());
            System.out.println();

            System.out.println("2. Rút tiền với OTP hợp lệ (123456):");
            System.out.println("   >> " + transactionService.withdraw(500000, "123456"));
            System.out.println();

            System.out.println("3. Rút tiền với OTP sai:");
            System.out.println("   >> " + transactionService.withdraw(500000, "000000"));
            System.out.println();

            System.out.println("4. Rút tiền với OTP rỗng (chuỗi rỗng):");
            System.out.println("   >> " + transactionService.withdraw(500000, ""));
            System.out.println();

            System.out.println("5. Rút tiền với OTP null:");
            System.out.println("   >> " + transactionService.withdraw(500000, null));
            System.out.println();

            System.out.println("6. Chuyển khoản với OTP hợp lệ:");
            System.out.println("   >> " + transactionService.transfer("NguyenVanA", 200000, "123456"));
            System.out.println();

            System.out.println("7. Chuyển khoản với OTP rỗng:");
            System.out.println("   >> " + transactionService.transfer("NguyenVanA", 200000, "   "));
        };
    }
}
