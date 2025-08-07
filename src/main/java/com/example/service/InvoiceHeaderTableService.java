package com.example.service;

import com.example.models.InvoiceHeaderTable;

import java.util.List;

public interface InvoiceHeaderTableService {
    InvoiceHeaderTable create(InvoiceHeaderTable invoice);
    InvoiceHeaderTable getById(Integer invoiceId);
    List<InvoiceHeaderTable> getByBookingId(Integer bookingId);
    List<InvoiceHeaderTable> getByMemberId(String memberId);
    List<InvoiceHeaderTable> listAll();
    InvoiceHeaderTable update(Integer invoiceId, InvoiceHeaderTable updated);
    void delete(Integer invoiceId);
}
