package com.schoolfee.School_fee_payment;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    List<Invoice> findByStudentStudentId(String studentId);  // CORRECT NAME
}
