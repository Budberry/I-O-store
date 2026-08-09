import React, { useCallback, useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../../services/api";
import { getOrCreateCartSessionId } from "../../utils/session";

const CartManagement = () => {
  const [cartItems, setCartItems] = useState([]);
  const [loading, setLoading] = useState(true);
  const [message, setMessage] = useState("");
  const navigate = useNavigate();

  const loadCart = useCallback(async () => {
    try {
      const response = await api.get(`/cart/${getOrCreateCartSessionId()}`);
      setCartItems(response.data);
    } catch (error) {
      if (error.response?.status === 404) {
        setCartItems([]);
        return;
      }

      console.error(error);
      setMessage("Unable to load your cart.");
    } finally {
      setLoading(false);
    }
  }, []);

  useEffect(() => {
    loadCart();
  }, [loadCart]);

  const removeItem = async (itemId) => {
    try {
      await api.delete(`/cart/${getOrCreateCartSessionId()}/items/${itemId}`);
      await loadCart();
    } catch (error) {
      console.error(error);
      setMessage("Could not remove that item.");
    }
  };

  const total = cartItems.reduce(
    (sum, item) => sum + item.product.price * item.quantity,
    0
  );

  if (loading) return <p>Loading cart...</p>;

  return (
    <div className="page">
      <h2>Your Cart</h2>
      {message && <p>{message}</p>}
      {cartItems.length === 0 ? (
        <p>No items in cart</p>
      ) : (
        <>
          {cartItems.map((item) => (
            <div key={item.id} className="cart-item">
              <span>
                {item.product.name} x {item.quantity} - Rs. {item.product.price}
              </span>
              <button onClick={() => removeItem(item.id)}>Remove</button>
            </div>
          ))}
          <p>Total: Rs. {total.toFixed(2)}</p>
        </>
      )}
      <button disabled={!cartItems.length} onClick={() => navigate("/checkout")}>
        Proceed to Checkout
      </button>
    </div>
  );
};

export default CartManagement;
