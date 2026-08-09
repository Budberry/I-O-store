import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { getOrCreateCartSessionId } from "../../utils/session";

const Checkout = () => {

    const [error, setError] = useState("");

    const navigate = useNavigate();

    const handleSubmit = (e) => {

        e.preventDefault();

        setError("");

        try {

            const sessionId =
                getOrCreateCartSessionId();

            if (!sessionId) {
                setError(
                    "Unable to identify your cart. Please try again."
                );
                return;
            }

            // Keep the guest cart session available
            // after authentication.
            localStorage.setItem(
                "checkoutSessionId",
                sessionId
            );

            navigate("/auth");

        } catch (requestError) {

            console.error(
                "Checkout error:",
                requestError
            );

            setError(
                "Unable to continue to checkout."
            );
        }
    };

    return (
        <div>

            <h2>Checkout</h2>

            <p>
                Please verify your account before
                proceeding to payment.
            </p>

            {error && (
                <p>{error}</p>
            )}

            <button
                onClick={handleSubmit}
            >
                Continue to OTP
            </button>

        </div>
    );
};

export default Checkout;