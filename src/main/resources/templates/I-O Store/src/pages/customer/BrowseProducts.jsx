import React, { useState, useEffect } from "react";
import api from "../../services/api";
import { getOrCreateCartSessionId } from "../../utils/session";

const BrowseProducts = () => {
  const [products, setProducts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [addingProductId, setAddingProductId] = useState(null);
  const [message, setMessage] = useState("");

  useEffect(() => {
    const loadProducts = async () => {
      try {
        const response = await api.get("/products");
        setProducts(response.data);
      } catch (error) {
        console.error(error);
        setMessage("Unable to load products right now.");
      } finally {
        setLoading(false);
      }
    };

    loadProducts();
  }, []);

  const addToCart = async (productId) => {
    setAddingProductId(productId);
    setMessage("");

    try {
      await api.post("/cart/add", {
        sessionId: getOrCreateCartSessionId(),
        productId,
        quantity: 1,
      });
      setMessage("Product added to cart.");
    } catch (error) {
      console.error(error);
      setMessage("Could not add the product to your cart.");
    } finally {
      setAddingProductId(null);
    }
  };

  if (loading) return <p>Loading products...</p>;

  return (
    <div className="page">
      <h2>Browse Products</h2>
      {message && <p>{message}</p>}
      <div className="grid">
        {products.map((product) => (
          <div key={product.id} className="card">
            <img
              src={product.imageUrl || "https://via.placeholder.com/320x200?text=Product"}
              alt={product.name}
            />
            <h3>{product.name}</h3>
            <p>{product.description}</p>
            <p>Rs. {product.price}</p>
            <button
              onClick={() => addToCart(product.id)}
              disabled={addingProductId === product.id}
            >
              {addingProductId === product.id ? "Adding..." : "Add to Cart"}
            </button>
          </div>
        ))}
      </div>
    </div>
  );
};

export default BrowseProducts;
