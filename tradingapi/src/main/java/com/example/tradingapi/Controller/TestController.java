package com.example.tradingapi.Controller;
import com.example.tradingapi.Entity.StockOrder;
import com.example.tradingapi.Enum.BuySell;
import com.example.tradingapi.Service.StockOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import com.example.tradingapi.Service.StockOrderService;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/test")
public class TestController {

    private final StockOrderService service;

    @Autowired
    public TestController(StockOrderService service) {
        this.service = service;
    }

    private List<StockOrder> orderList = new ArrayList<>();






    @PostMapping
    public StockOrder createOrder(@RequestBody StockOrder order){
        System.out.println("Received order: " + order);
        service.saveorder(order);
        return order;
    }


    @GetMapping("/orders")
    public List<StockOrder> getAllOrders() {
        return service.getAllOrders();
    }

    @GetMapping("/orders/{id}")
    public Optional<StockOrder> findById(@PathVariable int id){
        return service.returnById(id);
    }

    @PutMapping("/orders/{id}")
    public boolean updateOrder(@RequestBody StockOrder order, @PathVariable int id){
        return service.updateById(order, id);
    }

    @DeleteMapping("orders/{id}")
    public boolean deleteOrder(@PathVariable int id){
        return service.deleteById(id);
    }

}
