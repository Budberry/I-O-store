import React, { useEffect, useState } from "react";
import api from "../../services/api";

const ManageProducts = () => {
  const [products, setProducts] = useState([]);

  const loadProducts = async () => {
    const response = await api.get("/products");
    setProducts(response.data);
  };

  useEffect(() => {
    loadProducts().catch(console.error);
  }, []);

  const deleteProduct = async (productId) => {
    await api.delete(`/admin/products/${productId}`);
    await loadProducts();
  };

  return (
    <div className="page">
      <h2>All Products</h2>
      {products.map((product) => (
        <div key={product.id}>
          {product.name} - Rs. {product.price}
          <button onClick={() => deleteProduct(product.id)}>Delete</button>
        </div>
      ))}
    </div>
  );
};

export default ManageProducts;
