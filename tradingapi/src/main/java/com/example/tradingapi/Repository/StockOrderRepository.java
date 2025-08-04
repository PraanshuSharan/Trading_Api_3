package com.example.tradingapi.Repository;

import com.example.tradingapi.Entity.StockOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockOrderRepository extends JpaRepository<StockOrder, Integer> {
    // You can define custom query methods here if needed
}
