import React from "react";
import { BrowserRouter as Router, Routes, Route } from "react-router-dom";
import { AuthProvider } from "./contexts/AuthContext";
import ProtectedRoute from "./components/ProtectedRoute";
import Navbar from "./components/Navbar";
import Login from "./pages/auth/Login";
import Signup from "./pages/auth/Signup";
import BrowseProducts from "./pages/customer/BrowseProducts";
import CartManagement from "./pages/customer/CartManagement";
import Checkout from "./pages/customer/Checkout";
import OTPAuth from "./pages/customer/OTPAuth";
import Payment from "./pages/customer/Payment";
import OrderConfirmation from "./pages/customer/OrderConfirmation";
import MerchantRegistration from "./pages/merchant/MerchantRegistration";
import MerchantApproval from "./pages/merchant/MerchantApproval";
import ManageMerchantProducts from "./pages/merchant/ManageMerchantProducts";
import ManageMerchants from "./pages/admin/ManageMerchants";
import ManageProducts from "./pages/admin/ManageProducts";
import ManageCustomers from "./pages/admin/ManageCustomers";
import ManageAdmins from "./pages/admin/ManageAdmins";
import ViewOrders from "./pages/admin/ViewOrders";

const App = () => (
  <AuthProvider>
    <Router>
      <Navbar />
      <Routes>
        <Route path="/" element={<BrowseProducts />} />
        <Route path="/products" element={<BrowseProducts />} />
        <Route path="/login" element={<Login />} />
        <Route path="/signup" element={<Signup />} />
        <Route path="/merchant/register" element={<MerchantRegistration />} />
        <Route path="/merchant/approval" element={<MerchantApproval />} />

        <Route
          path="/cart"
          element={<CartManagement />}
        />
        <Route
          path="/checkout"
          element={<Checkout />}
        />
        <Route
          path="/auth"
          element={<OTPAuth />}
        />
        <Route
          path="/payment"
          element={
            <ProtectedRoute roles={["CUSTOMER"]}>
              <Payment />
            </ProtectedRoute>
          }
        />
        <Route
          path="/order-confirmation"
          element={
            <ProtectedRoute roles={["CUSTOMER"]}>
              <OrderConfirmation />
            </ProtectedRoute>
          }
        />

        <Route
          path="/merchant/products"
          element={
            <ProtectedRoute roles={["MERCHANT"]}>
              <ManageMerchantProducts />
            </ProtectedRoute>
          }
        />

        <Route
          path="/admin/merchants"
          element={
            <ProtectedRoute roles={["ADMIN", "SUPER_ADMIN"]}>
              <ManageMerchants />
            </ProtectedRoute>
          }
        />
        <Route
          path="/admin/products"
          element={
            <ProtectedRoute roles={["ADMIN", "SUPER_ADMIN"]}>
              <ManageProducts />
            </ProtectedRoute>
          }
        />
        <Route
          path="/admin/customers"
          element={
            <ProtectedRoute roles={["ADMIN", "SUPER_ADMIN"]}>
              <ManageCustomers />
            </ProtectedRoute>
          }
        />
        <Route
          path="/admin/admins"
          element={
            <ProtectedRoute roles={["ADMIN", "SUPER_ADMIN"]}>
              <ManageAdmins />
            </ProtectedRoute>
          }
        />
        <Route
          path="/admin/orders"
          element={
            <ProtectedRoute roles={["ADMIN", "SUPER_ADMIN"]}>
              <ViewOrders />
            </ProtectedRoute>
          }
        />
      </Routes>
    </Router>
  </AuthProvider>
);

export default App;
