import React, { useEffect, useState } from "react";
import api from "../../services/api";

const ManageCustomers = () => {
  const [customers, setCustomers] = useState([]);

  const loadCustomers = async () => {
    const response = await api.get("/admin/customers");
    setCustomers(response.data);
  };

  useEffect(() => {
    loadCustomers().catch(console.error);
  }, []);

  const updateStatus = async (customerId, active) => {
    const action = active ? "suspend" : "activate";
    await api.put(`/admin/users/${customerId}/${action}`);
    await loadCustomers();
  };

  return (
    <div className="page">
      <h2>Manage Customers</h2>
      {customers.map((customer) => (
        <div key={customer.id}>
          {customer.name} - {customer.email} - {customer.active ? "Active" : "Suspended"}
          <button onClick={() => updateStatus(customer.id, customer.active)}>
            {customer.active ? "Suspend" : "Activate"}
          </button>
        </div>
      ))}
    </div>
  );
};

export default ManageCustomers;
