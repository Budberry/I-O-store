import React, { useEffect, useState } from "react";
import api from "../../services/api";

const ManageMerchants = () => {
  const [requests, setRequests] = useState([]);

  const loadRequests = async () => {
    const response = await api.get("/admin/merchant-requests");
    setRequests(response.data);
  };

  useEffect(() => {
    loadRequests().catch(console.error);
  }, []);

  const reviewRequest = async (id, action) => {
    await api.put(`/admin/merchant-request/${id}/${action}`);
    await loadRequests();
  };

  return (
    <div className="page">
      <h2>Manage Merchants</h2>
      {requests.map((request) => (
        <div key={request.id}>
          <p>
            {request.ownerName} - {request.businessName} ({request.status})
          </p>
          <button onClick={() => reviewRequest(request.id, "approve")}>Approve</button>
          <button onClick={() => reviewRequest(request.id, "reject")}>Reject</button>
        </div>
      ))}
    </div>
  );
};

export default ManageMerchants;
