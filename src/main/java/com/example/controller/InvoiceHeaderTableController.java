package com.example.controller;

import com.example.models.InvoiceHeaderTable;
import com.example.service.InvoiceHeaderTableService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoices")
public class InvoiceHeaderTableController {

    private final InvoiceHeaderTableService service;

    public InvoiceHeaderTableController(InvoiceHeaderTableService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<InvoiceHeaderTable> create(@RequestBody InvoiceHeaderTable invoice) {
        return ResponseEntity.ok(service.create(invoice));
    }

    @GetMapping("/{id}")
    public ResponseEntity<InvoiceHeaderTable> getById(@PathVariable Integer id) {
        InvoiceHeaderTable invoice = service.getById(id);
        if (invoice == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(invoice);
    }

    @GetMapping("/by-booking/{bookingId}")
    public ResponseEntity<List<InvoiceHeaderTable>> getByBookingId(@PathVariable Integer bookingId) {
        return ResponseEntity.ok(service.getByBookingId(bookingId));
    }

    @GetMapping("/by-member/{memberId}")
    public ResponseEntity<List<InvoiceHeaderTable>> getByMemberId(@PathVariable String memberId) {
        return ResponseEntity.ok(service.getByMemberId(memberId));
    }


    @GetMapping
    public ResponseEntity<List<InvoiceHeaderTable>> listAll() {
        return ResponseEntity.ok(service.listAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<InvoiceHeaderTable> update(@PathVariable Integer id, @RequestBody InvoiceHeaderTable updated) {
        InvoiceHeaderTable result = service.update(id, updated);
        if (result == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
