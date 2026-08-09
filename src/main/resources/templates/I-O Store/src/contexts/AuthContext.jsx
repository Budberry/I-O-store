import React, { createContext, useState, useEffect } from "react";
import { jwtDecode } from "jwt-decode";
import api, { setAuthToken } from "../services/api";

export const AuthContext = createContext();

const parseUserFromToken = (token) => {
  if (!token) {
    return null;
  }

  try {
    const decoded = jwtDecode(token);

    if (decoded.exp * 1000 <= Date.now()) {
      return null;
    }

    return {
      id: decoded.userId,
      name: decoded.name,
      email: decoded.sub,
      role: decoded.role,
    };
  } catch {
    return null;
  }
};

export const AuthProvider = ({ children }) => {
  const [accessToken, setAccessTokenState] = useState(() => localStorage.getItem("accessToken"));
  const [user, setUser] = useState(() => parseUserFromToken(localStorage.getItem("accessToken")));

  useEffect(() => {
    if (accessToken) {
      const parsedUser = parseUserFromToken(accessToken);

      if (!parsedUser) {
        logout();
        return;
      }

      setAuthToken(accessToken);
      setUser(parsedUser);
      return;
    }

    setAuthToken(null);
    setUser(null);
  }, [accessToken]);

  const setAccessToken = (token) => {
    if (token) {
      localStorage.setItem("accessToken", token);
    } else {
      localStorage.removeItem("accessToken");
    }

    setAccessTokenState(token);
  };

  const login = async (credentials) => {
    const res = await api.post("/auth/login", credentials);
    setAccessToken(res.data.token);
  };

  const signup = async (data) => {
    await api.post("/auth/register", data);
  };

  const logout = () => {
    setAccessToken(null);
  };

  return (
    <AuthContext.Provider value={{ user, accessToken, isAuthenticated: Boolean(user), login, signup, logout }}>
      {children}
    </AuthContext.Provider>
  );
};
