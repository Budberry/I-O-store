import React, { useContext } from "react";
import { Link } from "react-router-dom";
import { AuthContext } from "../contexts/AuthContext";

const Navbar = () => {
    const { user, logout } = useContext(AuthContext);
    return (
        <nav className="navbar">
            <Link to="/">Shop</Link>
            <Link to="/merchant/register">Become a Merchant</Link>
            {user && user.role === "CUSTOMER" && <Link to="/cart">Cart</Link>}
            {user && user.role === "MERCHANT" && <Link to="/merchant/products">My Products</Link>}
            {user && user.role === "ADMIN" && <Link to="/admin/merchants">Admin Panel</Link>}
            {user ? (
                <>
                    <span>{user.name || user.email}</span>
                    <button onClick={logout}>Logout</button>
                </>
            ) : (
                <>
                    <Link to="/login">Login</Link>
                    <Link to="/signup">Signup</Link>
                </>
            )}
        </nav>
    );
};

export default Navbar;
