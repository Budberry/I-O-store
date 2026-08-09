import React, { useEffect, useState } from "react";
import api from "../../services/api";

const ManageAdmins = () => {
  const [admins, setAdmins] = useState([]);

  useEffect(() => {
    const loadAdmins = async () => {
      const response = await api.get("/admin/users");
      setAdmins(
        response.data.filter((user) => user.role === "ADMIN" || user.role === "SUPER_ADMIN")
      );
    };

    loadAdmins().catch(console.error);
  }, []);

  return (
    <div className="page">
      <h2>Manage Admins</h2>
      {admins.map((admin) => (
        <div key={admin.id}>
          {admin.name} - {admin.email} ({admin.role})
        </div>
      ))}
    </div>
  );
};

export default ManageAdmins;
