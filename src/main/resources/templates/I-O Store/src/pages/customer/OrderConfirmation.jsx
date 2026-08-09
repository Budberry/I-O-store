import React from "react";
import { useLocation } from "react-router-dom";

const OrderConfirmation = () => {
  const location = useLocation();
  const orderId = location.state?.orderId ?? localStorage.getItem("latestOrderId");
  const paymentId = location.state?.paymentId ?? localStorage.getItem("latestPaymentId");

  return (
    <div className="page">
      <h2>Order Confirmed!</h2>
      <p>Thank you for your purchase.</p>
      <p>Order ID: {orderId}</p>
      <p>Payment ID: {paymentId}</p>
    </div>
  );
};

export default OrderConfirmation;
