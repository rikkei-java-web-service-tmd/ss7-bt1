package com.bank.digital.transaction.controller;

import com.bank.digital.transaction.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TransactionController implements CommandLineRunner {

    @Autowired
    private TransactionService transactionService;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== BẮT ĐẦU KIỂM TRA AOP ===");
        
        boolean result = transactionService.processPayment("ACC123456", 1000.0);
        System.out.println("Kết quả thanh toán: " + (result ? "Thành công" : "Thất bại"));
        
        System.out.println("\n=== KẾT THÚC KIỂM TRA AOP ===");
    }
}
