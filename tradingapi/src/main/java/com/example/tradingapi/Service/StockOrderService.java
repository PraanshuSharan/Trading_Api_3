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

    public boolean updateById(StockOrder order, int id){
        Optional<StockOrder> prevOrderOpt = repository.findById(id);
        if(prevOrderOpt.isPresent()){

            StockOrder prevOrder = prevOrderOpt.get();
            prevOrder.setPrice(order.getPrice());
            prevOrder.setBuyOrSell(order.getBuyOrSell());
            prevOrder.setStockName(order.getStockName());
            prevOrder.setVolume(order.getVolume());
            prevOrder.setStatusCode(order.getStatusCode());
            repository.save(prevOrder);
            return true;
        }

        return false;
    }

    public boolean deleteById(int id){
        Optional<StockOrder> order=repository.findById(id);
        if(order.isPresent()){
            repository.deleteById(id);
            return true;
        }
        return false;

    }

}
