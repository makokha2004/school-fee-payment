package com.schoolfee.School_fee_payment;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.math.BigDecimal;
import java.util.Optional;
import java.time.LocalDate;
import java.time.LocalDateTime;

@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001", "http://localhost:3002", "http://192.168.1.100:3001"})
@RestController
@RequestMapping("/api")
public class InvoiceController {

    private final InvoiceRepository invoiceRepository;
    private final StudentRepository studentRepository;
    private final PaymentRepository paymentRepository;

    @Autowired
    public InvoiceController(InvoiceRepository invoiceRepository,
                             StudentRepository studentRepository,
                             PaymentRepository paymentRepository) {
        this.invoiceRepository = invoiceRepository;
        this.studentRepository = studentRepository;
        this.paymentRepository = paymentRepository;
    }

    @GetMapping("/invoice/{studentId}")
    public ResponseEntity<List<Invoice>> getInvoicesByStudent(@PathVariable String studentId) {
        return ResponseEntity.ok(invoiceRepository.findByStudentStudentId(studentId));
    }

    @PostMapping("/test-data")
    public ResponseEntity<String> addTestData() {
        try {
            Optional<Student> existingOpt = studentRepository.findByStudentId("STU-001");
            Student student;

            if (existingOpt.isPresent()) {
                student = existingOpt.get();
            } else {
                student = new Student();
                student.setStudentId("STU-001");
                student.setName("John Doe");
                student.setParentContact("john@example.com");
                studentRepository.save(student);
            }

            List<Invoice> existingInvoices = invoiceRepository.findByStudentStudentId("STU-001");
            for (Invoice inv : existingInvoices) {
                invoiceRepository.delete(inv);
            }

            Invoice invoice = new Invoice();
            invoice.setStudent(student);
            invoice.setAmount(new BigDecimal("500.00"));
            invoice.setDueDate(LocalDate.now().plusDays(30));
            invoice.setStatus("PENDING");
            invoiceRepository.save(invoice);

            return ResponseEntity.ok("Test data added - Invoice ID: " + invoice.getId());
        } catch (Exception ex) {
            return ResponseEntity.internalServerError()
                    .body("Failed to create test data: " + ex.getMessage());
        }
    }

    @PutMapping("/pay/{id}")
    public ResponseEntity<String> processPayment(@PathVariable Long id, @RequestBody PaymentRequest request) {
        return completePayment(id, request);
    }

    @PutMapping("/pay/{invoiceId}")
    public ResponseEntity<String> completePayment(@PathVariable Long invoiceId,
                                                  @RequestBody PaymentRequest request) {
        try {
            if (request == null || request.getAmount() == null) {
                return ResponseEntity.badRequest().body("Invalid payment request");
            }

            Invoice invoice = invoiceRepository.findById(invoiceId).orElse(null);
            if (invoice == null) {
                return ResponseEntity.badRequest().body("Invoice not found");
            }

            if (!"PENDING".equals(invoice.getStatus())) {
                return ResponseEntity.badRequest().body("Invoice already paid");
            }

            BigDecimal paymentAmount = new BigDecimal(request.getAmount().toString());
            invoice.setStatus("PAID");
            invoiceRepository.save(invoice);

            Payment payment = new Payment();
            payment.setInvoice(invoice);
            payment.setAmount(paymentAmount);
            payment.setPaymentDate(LocalDateTime.now());
            payment.setTransactionId("TXN-" + System.currentTimeMillis());
            paymentRepository.save(payment);

            return ResponseEntity.ok("Payment completed. Transaction ID: " + payment.getTransactionId());
        } catch (Exception ex) {
            return ResponseEntity.internalServerError().body("Payment failed: " + ex.getMessage());
        }
    }
}
