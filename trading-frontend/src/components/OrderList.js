import React, { useEffect, useState } from 'react';
import axios from 'axios';
import './OrderList.css';

const OrderList = () => {
  const [orders, setOrders] = useState([]);

  const fetchOrders = async () => {
    try {
      const res = await axios.get('http://localhost:8080/test/orders');
      setOrders(res.data);
    } catch (err) {
      console.error('Error fetching orders:', err);
    }
  };

  useEffect(() => {
    fetchOrders();
  }, []);

  return (
    <div className="order-list">
      <h2>All Orders</h2>
      <table>
        <thead>
          <tr>
            <th>ID</th>
            <th>Stock</th>
            <th>Code</th>
            <th>Quantity</th>
            <th>Price</th>
            <th>Type</th>
          </tr>
        </thead>
        <tbody>
          {orders.map(order => (
            <tr key={order.id}>
              <td>{order.id}</td>
              <td>{order.stockName}</td>
              <td>{order.stockCode}</td>
              <td>{order.quantity}</td>
              <td>{order.price}</td>
              <td>{order.buyOrSell}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
};

export default OrderList;