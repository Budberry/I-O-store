const CART_SESSION_KEY = "cartSessionId";

export const getOrCreateCartSessionId = () => {
  const existingSessionId = localStorage.getItem(CART_SESSION_KEY);

  if (existingSessionId) {
    return existingSessionId;
  }

  const newSessionId =
    typeof crypto !== "undefined" && crypto.randomUUID
      ? crypto.randomUUID()
      : `session-${Date.now()}`;

  localStorage.setItem(CART_SESSION_KEY, newSessionId);
  return newSessionId;
};
