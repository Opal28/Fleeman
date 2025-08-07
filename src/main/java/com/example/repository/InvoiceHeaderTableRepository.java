package com.example.repository;

import com.example.models.InvoiceHeaderTable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InvoiceHeaderTableRepository extends JpaRepository<InvoiceHeaderTable, Integer> {

    // Find invoices by bookingId
    List<InvoiceHeaderTable> findByBookingId(Integer bookingId);

    // Find invoices by userId
    List<InvoiceHeaderTable> findByMember_MemberId(String memberId);
}
