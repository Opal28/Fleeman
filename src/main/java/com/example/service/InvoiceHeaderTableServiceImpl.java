package com.example.service;

import com.example.models.InvoiceHeaderTable;
import com.example.repository.InvoiceHeaderTableRepository;
import com.example.service.InvoiceHeaderTableService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class InvoiceHeaderTableServiceImpl implements InvoiceHeaderTableService {

    private final InvoiceHeaderTableRepository repo;

    public InvoiceHeaderTableServiceImpl(InvoiceHeaderTableRepository repo) {
        this.repo = repo;
    }

    @Override
    @Transactional
    public InvoiceHeaderTable create(InvoiceHeaderTable invoice) {
        return repo.save(invoice);
    }

    @Override
    public InvoiceHeaderTable getById(Integer invoiceId) {
        return repo.findById(invoiceId).orElse(null);
    }

    @Override
    public List<InvoiceHeaderTable> getByBookingId(Integer bookingId) {
        return repo.findByBookingId(bookingId);
    }

    @Override
    public List<InvoiceHeaderTable> getByMemberId(String memberId) {
        return repo.findByMember_MemberId(memberId);
    }


    @Override
    public List<InvoiceHeaderTable> listAll() {
        return repo.findAll();
    }

    @Override
    @Transactional
    public InvoiceHeaderTable update(Integer invoiceId, InvoiceHeaderTable updated) {
        InvoiceHeaderTable existing = repo.findById(invoiceId).orElse(null);
        if (existing != null) {
            existing.setInvoiceDate(updated.getInvoiceDate());
            existing.setBookingId(updated.getBookingId());
            existing.setRate(updated.getRate());
            existing.setHandoverDate(updated.getHandoverDate());
            existing.setReturnDate(updated.getReturnDate());
            existing.setPickupLocation(updated.getPickupLocation());
            existing.setDropLocation(updated.getDropLocation());
            existing.setMember(updated.getMember());

            existing.setCarId(updated.getCarId());
            existing.setRentalAmount(updated.getRentalAmount());
            return repo.save(existing);
        }
        return null;
    }

    @Override
    @Transactional
    public void delete(Integer invoiceId) {
        repo.deleteById(invoiceId);
    }
}
