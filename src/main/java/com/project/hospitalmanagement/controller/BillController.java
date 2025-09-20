package com.project.hospitalmanagement.controller;

import com.project.hospitalmanagement.model.Bill;
import com.project.hospitalmanagement.service.BillService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/bill")
public class BillController {

    private final BillService billService;

    public BillController(BillService billService) {
        this.billService = billService;
    }

    @GetMapping
    public List<Bill> getAllBills() {
        return billService.getAllBills();
    }

    @GetMapping("/{id}")
    public Bill getBillById(@PathVariable long id) {
        return billService.getBillById(id);
    }

    @PostMapping
    public void setBill(@RequestBody Bill bill) {
        billService.setBill(bill);
    }

    @PutMapping("/{id}")
    public void updateBill(@PathVariable long id) {
        billService.updateBill(id);
    }

    @DeleteMapping("/{id}")
    public void deleteBill(@PathVariable long id) {
        billService.deleteBill(id);
    }
}
