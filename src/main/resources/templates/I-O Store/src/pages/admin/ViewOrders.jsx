import React, { useEffect, useState } from "react";
import api from "../../services/api";

const ViewOrders = () => {
  const [orders, setOrders] = useState([]);

  useEffect(() => {
    const loadOrders = async () => {
      const response = await api.get("/admin/orders");
      setOrders(response.data);
    };

    loadOrders().catch(console.error);
  }, []);

  return (
    <div className="page">
      <h2>View Orders</h2>
      {orders.map((order) => (
        <div key={order.id}>
          Order #{order.id} - {order.status} - Rs. {order.totalAmount}
        </div>
      ))}
    </div>
  );
};

export default ViewOrders;
