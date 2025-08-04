import React from 'react';
import OrderForm from './components/OrderForm';
import OrderList from './components/OrderList';
import './App.css';

function App() {
  const refreshOrders = () => {
    // Intentionally left empty; logic handled in OrderList
  };

  return (
    <div className="App">
      <h1>Trading API Dashboard</h1>
      <OrderForm refreshOrders={refreshOrders} />
      <OrderList />
    </div>
  );
}

export default App;
