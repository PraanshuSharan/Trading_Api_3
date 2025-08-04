package com.example.tradingapi.Entity;


import com.example.tradingapi.Enum.BuySell;
import jakarta.persistence.*;
import com.example.tradingapi.Enum.StockName;

@Entity
@Table(name = "stock_orders")
public class StockOrder {


    @Id
    private int id;


    public StockName getStockName() {
        return stockName;
    }

    public void setStockName(StockName stockName) {
        this.stockName = stockName;
    }

    @Enumerated(EnumType.STRING)
    private StockName stockName;

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    public int getStatusCode() {
        return StatusCode;
    }

    public void setStatusCode(int statusCode) {
        StatusCode = statusCode;
    }

    public BuySell getBuyOrSell() {
        return buyOrSell;
    }

    public void setBuyOrSell(BuySell buyOrSell) {
        this.buyOrSell = buyOrSell;
    }

    private float price;
    private int volume;
    private int StatusCode;


    @Enumerated(EnumType.STRING)
    private BuySell buyOrSell;




}
