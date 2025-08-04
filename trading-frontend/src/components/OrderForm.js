import React, { useState, useEffect } from 'react';
import axios from 'axios';
import './OrderForm.css';

const OrderForm = ({ refreshOrders }) => {
  const [formData, setFormData] = useState({
    stockName: '',
    stockCode: '',
    quantity: '',
    price: '',
    buyOrSell: 'Buy'
  });

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      await axios.post('http://localhost:8080/test', formData);
      setFormData({ stockName: '', stockCode: '', quantity: '', price: '', buyOrSell: 'Buy' });
      refreshOrders();
    } catch (err) {
      console.error('Order submission failed:', err);
    }
  };

  return (
    <form className="order-form" onSubmit={handleSubmit}>
      <div className="form-row">
        <select name="stockName" value={formData.stockName} onChange={handleChange} required>
          <option value="">Select Stock</option>
          <option value="RELIANCE">Reliance</option>
          <option value="TCS">TCS</option>
          <option value="INFOSYS">Infosys</option>
          <option value="HDFC_BANK">HDFC Bank</option>
          <option value="ICICI_BANK">ICICI Bank</option>
          <option value="BAJAJ_FINANCE">Bajaj Finance</option>
          <option value="MARUTI">Maruti</option>
          <option value="ITC">ITC</option>
          <option value="HINDUNILVR">Hindustan Unilever</option>
          <option value="WIPRO">Wipro</option>
        </select>
        <input
          type="text"
          name="stockCode"
          placeholder="Stock Code"
          value={formData.stockCode}
          onChange={handleChange}
          required
        />
        <input
          type="number"
          name="quantity"
          placeholder="Quantity"
          value={formData.quantity}
          onChange={handleChange}
          required
        />
        <input
          type="number"
          step="0.01"
          name="price"
          placeholder="Price"
          value={formData.price}
          onChange={handleChange}
          required
        />
        <select name="buyOrSell" value={formData.buyOrSell} onChange={handleChange}>
          <option value="Buy">Buy</option>
          <option value="Sell">Sell</option>
        </select>
        <button type="submit">Submit</button>
      </div>
    </form>
  );
};

export default OrderForm;