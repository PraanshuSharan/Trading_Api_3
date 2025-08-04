package com.example.tradingapi.Service;

import com.example.tradingapi.Entity.StockOrder;
import com.example.tradingapi.Repository.StockOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StockOrderService {

    private final StockOrderRepository repository;
    @Autowired
    public StockOrderService(StockOrderRepository repository) {
        this.repository = repository;
    }

    public StockOrder saveorder(StockOrder order){
        return repository.save(order);
    }


    public List<StockOrder> getAllOrders(){
        return repository.findAll();
    }

    public Optional<StockOrder> returnById(int id){
        return Optional.ofNullable(repository.findById(id).orElse(null));
    }

}
