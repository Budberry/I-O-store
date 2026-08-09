import React, { useContext, useState } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import { AuthContext } from "../../contexts/AuthContext";
import api from "../../services/api";

const Payment = () => {
  const { user } = useContext(AuthContext);
  const [method, setMethod] = useState("RAZORPAY");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
  const location = useLocation();
  const navigate = useNavigate();
  const orderId = location.state?.orderId ?? Number(localStorage.getItem("latestOrderId"));

  const handlePayment = async () => {
    if (!orderId || !user?.id) {
      setError("Missing order or customer details.");
      return;
    }

    setLoading(true);
    setError("");

    try {
      const createResponse = await api.post("/payments/create", {
        orderId,
        customerId: user.id,
        paymentGateway: method,
      });

      const paymentId = createResponse.data.id;
      const transactionId = `TXN-${Date.now()}`;

      await api.put(`/payments/${paymentId}/success`, null, {
        params: { txnId: transactionId },
      });

      localStorage.setItem("latestPaymentId", String(paymentId));
      navigate("/order-confirmation", {
        state: { orderId, paymentId, transactionId },
      });
    } catch (requestError) {
      console.error(requestError);
      setError("Payment failed. Please try again.");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="page">
      <h2>Payment</h2>
      <select value={method} onChange={(e) => setMethod(e.target.value)}>
        <option value="RAZORPAY">Razorpay</option>
        <option value="CARD">Card</option>
        <option value="COD">Cash on Delivery</option>
      </select>
      {error && <p className="error">{error}</p>}
      <button onClick={handlePayment} disabled={loading}>
        {loading ? "Processing..." : "Pay Now"}
      </button>
    </div>
  );
};

export default Payment;
