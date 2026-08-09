import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../../services/api";

const MerchantRegistration = () => {
  const [form, setForm] = useState({
    ownerName: "",
    businessName: "",
    email: "",
    mobile: "",
    gstNumber: "",
  });
  const [error, setError] = useState("");
  const [submitting, setSubmitting] = useState(false);
  const navigate = useNavigate();

  const handleSubmit = async (e) => {
    e.preventDefault();
    setSubmitting(true);
    setError("");

    try {
      await api.post("/merchant-request/request", form);
      navigate("/merchant/approval");
    } catch (requestError) {
      console.error(requestError);
      setError("Could not submit the merchant request.");
    } finally {
      setSubmitting(false);
    }
  };

  return (
    <div className="page">
      <h2>Merchant Registration</h2>
      <form onSubmit={handleSubmit}>
        <input
          placeholder="Owner Name"
          value={form.ownerName}
          onChange={(e) => setForm({ ...form, ownerName: e.target.value })}
        />
        <input
          placeholder="Business Name"
          value={form.businessName}
          onChange={(e) => setForm({ ...form, businessName: e.target.value })}
        />
        <input
          placeholder="Email"
          value={form.email}
          onChange={(e) => setForm({ ...form, email: e.target.value })}
        />
        <input
          placeholder="Mobile"
          value={form.mobile}
          onChange={(e) => setForm({ ...form, mobile: e.target.value })}
        />
        <input
          placeholder="GST Number"
          value={form.gstNumber}
          onChange={(e) => setForm({ ...form, gstNumber: e.target.value })}
        />
        {error && <p className="error">{error}</p>}
        <button type="submit" disabled={submitting}>
          {submitting ? "Submitting..." : "Submit"}
        </button>
      </form>
    </div>
  );
};

export default MerchantRegistration;
