import React, { useState, useContext } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import api from "../../services/api";
import { AuthContext } from "../../contexts/AuthContext";

const OTPAuth = () => {

    const [form, setForm] = useState({
        mobile: "",
        otp: ""
    });

    const [message, setMessage] = useState("");
    const [error, setError] = useState("");
    const [sending, setSending] = useState(false);
    const [verifying, setVerifying] = useState(false);

    const location = useLocation();
    const navigate = useNavigate();

    const { login } = useContext(AuthContext);

    const orderId =
        location.state?.orderId ??
        Number(localStorage.getItem("latestOrderId"));

    const sendOtp = async () => {

        setSending(true);
        setError("");
        setMessage("");

        try {

            const response = await api.post(
                "/otp/send",
                {
                    mobile: form.mobile
                }
            );

            setMessage(response.data);

        } catch (requestError) {

            console.error(
                "OTP send error:",
                requestError
            );

            setError(
                requestError.response?.data?.message ||
                "Unable to send OTP."
            );

        } finally {

            setSending(false);
        }
    };


    const verifyOtp = async () => {

        setVerifying(true);
        setError("");

        try {

            const response = await api.post(
                "/otp/verify",
                form
            );

            console.log(
                "OTP verification response:",
                response.data
            );

            const token =
                response.data;

            if (!token) {

                throw new Error(
                    "JWT token was not returned by the backend."
                );
            }

            login(token);

            navigate(
                "/payment",
                {
                    state: {
                        orderId
                    }
                }
            );

        } catch (requestError) {

            console.error(
                "OTP verification error:",
                requestError
            );

            setError(
                requestError.response?.data?.message ||
                requestError.message ||
                "OTP verification failed."
            );

        } finally {

            setVerifying(false);
        }
    };


    return (
        <div>

            <h2>OTP Authentication</h2>

            <input
                placeholder="Mobile number"
                value={form.mobile}
                onChange={(e) =>
                    setForm({
                        ...form,
                        mobile: e.target.value
                    })
                }
            />

            <button
                onClick={sendOtp}
                disabled={
                    !form.mobile ||
                    sending
                }
            >
                {sending
                    ? "Sending..."
                    : "Send OTP"}
            </button>


            <input
                placeholder="Enter OTP"
                value={form.otp}
                onChange={(e) =>
                    setForm({
                        ...form,
                        otp: e.target.value
                    })
                }
            />

            {message && (
                <p>{message}</p>
            )}

            {error && (
                <p>{error}</p>
            )}

            <button
                onClick={verifyOtp}
                disabled={
                    !form.mobile ||
                    !form.otp ||
                    verifying
                }
            >
                {verifying
                    ? "Verifying..."
                    : "Verify"}
            </button>

        </div>
    );
};

export default OTPAuth;