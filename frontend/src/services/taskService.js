import axios from "axios";

const API = axios.create({
  baseURL: "http://localhost:8080",
});

// attach token
API.interceptors.request.use((req) => {
  const token = localStorage.getItem("token");

  if (token) {
    req.headers.Authorization = `Bearer ${token}`;
  }

  return req;
});

// create task
export const createTask = async (taskData) => {
  const response = await API.post("/tasks", taskData);
  return response.data;
};

// get all tasks
export const getTasks = async () => {
  const response = await API.get("/tasks");
  return response.data;
};