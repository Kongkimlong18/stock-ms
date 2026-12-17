package kh.edu.istad.stockms.repository;

import kh.edu.istad.stockms.model.PurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PurchaseOrderRepository
        extends JpaRepository<PurchaseOrder, Integer> {
}