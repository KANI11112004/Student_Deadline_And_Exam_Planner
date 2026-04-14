import axios from "axios";

// ✅ create API instance
const API = axios.create({
  baseURL: "http://localhost:8080",
});

API.interceptors.request.use((req) => {
  const token = localStorage.getItem("token");

  // ❗ Skip for login & signup
  if (
    token &&
    !req.url.includes("/auth/login") &&
    !req.url.includes("/auth/signup")
  ) {
    req.headers.Authorization = `Bearer ${token}`;
  }

  return req;
});

// signup
export const signupUser = async (name, email, password) => {
  const response = await API.post("/auth/signup", {
    name,
    email,
    password,
  });

  return response.data;
};

// login
export const loginUser = async (email, password) => {
  const response = await API.post("/auth/login", {
    email,
    password,
  });

  return response.data;
};