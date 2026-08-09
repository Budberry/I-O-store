import React, { useState, useContext } from "react";
import { useNavigate } from "react-router-dom";
import { AuthContext } from "../../contexts/AuthContext";

const Signup = () => {

    const { signup } = useContext(AuthContext);

    const [form, setForm] = useState({
        name: "",
        email: "",
        mobile: "",
        password: ""
    });

    const [error, setError] = useState("");

    const navigate = useNavigate();

    const handleSubmit = async (e) => {

        e.preventDefault();

        setError("");

        try {

            await signup(form);

            navigate("/login");

        } catch (error) {

            console.error("Signup error:", error);

            if (error.response) {

                console.log(
                    "Status:",
                    error.response.status
                );

                console.log(
                    "Response:",
                    error.response.data
                );

                setError(
                    error.response.data?.message ||
                    error.response.data ||
                    `Signup failed (${error.response.status})`
                );

            } else if (error.request) {

                setError(
                    "Unable to connect to the backend. Make sure Spring Boot is running."
                );

            } else {

                setError(
                    "Something went wrong during signup."
                );
            }
        }
    };

    return (

        <div className="page">

            <h2>Signup</h2>

            <form onSubmit={handleSubmit}>

                <input
                    type="text"
                    placeholder="Name"
                    value={form.name}
                    onChange={(e) =>
                        setForm({
                            ...form,
                            name: e.target.value
                        })
                    }
                    required
                />

                <input
                    type="email"
                    placeholder="Email"
                    value={form.email}
                    onChange={(e) =>
                        setForm({
                            ...form,
                            email: e.target.value
                        })
                    }
                    required
                />

                <input
                    type="tel"
                    placeholder="Mobile"
                    value={form.mobile}
                    onChange={(e) =>
                        setForm({
                            ...form,
                            mobile: e.target.value
                        })
                    }
                    required
                />

                <input
                    type="password"
                    placeholder="Password"
                    value={form.password}
                    onChange={(e) =>
                        setForm({
                            ...form,
                            password: e.target.value
                        })
                    }
                    required
                />

                {error && (
                    <p className="error">
                        {error}
                    </p>
                )}

                <button type="submit">
                    Signup
                </button>

            </form>

        </div>
    );
};

export default Signup;