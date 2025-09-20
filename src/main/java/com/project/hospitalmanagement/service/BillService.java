package com.project.hospitalmanagement.service;

import com.project.hospitalmanagement.model.Bill;
import com.project.hospitalmanagement.repository.BillRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BillService {

    BillRepository billRepository;

    public BillService(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    public List<Bill> getAllBills() {
        try {
            return null;
        } catch (Exception e) {
            System.out.println("Error message in getAllBills: " + e.getMessage());
            return null;
        }
    }

    public Bill getBillById(long id) {
        try {
            return null;
        } catch (Exception e) {
            System.out.println("Error message in getBillById: " + e.getMessage());
            return null;
        }
    }

    public void setBill(Bill bill) {
        try {
            // return null; // void so no return
        } catch (Exception e) {
            System.out.println("Error message in setting Bill: " + e.getMessage());
        }
    }

    public void updateBill(long id) {
        try {
            // update logic
        } catch (Exception e) {
            System.out.println("Error message in updateBill: " + e.getMessage());
        }
    }

    public void deleteBill(long id) {
        try {
            // delete logic
        } catch (Exception e) {
            System.out.println("Error message in deleting Bill: " + e.getMessage());
        }
    }
}
