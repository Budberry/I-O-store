import React, { useContext, useEffect, useState } from "react";
import { AuthContext } from "../../contexts/AuthContext";
import api from "../../services/api";

const ManageMerchantProducts = () => {
  const { user } = useContext(AuthContext);
  const [products, setProducts] = useState([]);
  const [form, setForm] = useState({
    name: "",
    description: "",
    category: "",
    brand: "",
    price: "",
    stock: "",
    imageUrl: "",
  });
  const [message, setMessage] = useState("");

  const loadProducts = async () => {
    if (!user?.id) {
      return;
    }

    const response = await api.get(`/merchant/products/user/${user.id}`);
    setProducts(response.data);
  };

  useEffect(() => {
    loadProducts().catch((error) => {
      console.error(error);
      setMessage("Could not load merchant products.");
    });
  }, [user?.id]);

  const addProduct = async () => {
    if (!form.name || !form.price || !user?.id) return;

    await api.post(`/merchant/products/user/${user.id}`, {
      ...form,
      price: Number(form.price),
      stock: Number(form.stock || 0),
    });

    setForm({
      name: "",
      description: "",
      category: "",
      brand: "",
      price: "",
      stock: "",
      imageUrl: "",
    });
    await loadProducts();
  };

  const deleteProduct = async (id) => {
    await api.delete(`/merchant/products/user/${user.id}/${id}`);
    await loadProducts();
  };

  return (
    <div className="page">
      <h2>Manage Products</h2>
      {message && <p>{message}</p>}
      <input
        placeholder="Product Name"
        value={form.name}
        onChange={(e) => setForm({ ...form, name: e.target.value })}
      />
      <input
        placeholder="Description"
        value={form.description}
        onChange={(e) => setForm({ ...form, description: e.target.value })}
      />
      <input
        placeholder="Category"
        value={form.category}
        onChange={(e) => setForm({ ...form, category: e.target.value })}
      />
      <input
        placeholder="Brand"
        value={form.brand}
        onChange={(e) => setForm({ ...form, brand: e.target.value })}
      />
      <input
        placeholder="Price"
        value={form.price}
        onChange={(e) => setForm({ ...form, price: e.target.value })}
      />
      <input
        placeholder="Stock"
        value={form.stock}
        onChange={(e) => setForm({ ...form, stock: e.target.value })}
      />
      <input
        placeholder="Image URL"
        value={form.imageUrl}
        onChange={(e) => setForm({ ...form, imageUrl: e.target.value })}
      />
      <button onClick={addProduct}>Add Product</button>
      <ul>
        {products.map((p) => (
          <li key={p.id}>
            {p.name} - Rs. {p.price}
            <button onClick={() => deleteProduct(p.id)}>Delete</button>
          </li>
        ))}
      </ul>
    </div>
  );
};

export default ManageMerchantProducts;
