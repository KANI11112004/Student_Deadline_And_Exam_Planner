import axios from "axios";

const BASE_URL = "http://localhost:8080/auth";

export const signupUser = async (name, email, password) => {
  const response = await axios.post(`${BASE_URL}/signup`, {
    name,
    email,
    password,
  });

  return response.data;
};