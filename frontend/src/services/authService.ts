import axios from "axios";
import { User, LoginCredentials, RegisterData, AuthResponse } from "../types";

const API_BASE_URL =
  import.meta.env.VITE_API_BASE_URL || "http://localhost:8080/api";

// Create axios instance with base configuration
const apiClient = axios.create({
  baseURL: API_BASE_URL,
  headers: {
    "Content-Type": "application/json",
  },
});

// Add request interceptor to include auth token
apiClient.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem("token");
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => Promise.reject(error)
);

// Add response interceptor to handle token expiration
apiClient.interceptors.response.use(
  (response) => response,
  (error) => {
    if (error.response?.status === 401) {
      localStorage.removeItem("token");
      window.location.href = "/login";
    }
    return Promise.reject(error);
  }
);

export const login = async (
  credentials: LoginCredentials
): Promise<AuthResponse> => {
  try {
    const response = await apiClient.post("/auth/login", credentials);
    return response.data;
  } catch (error: any) {
    throw new Error(error.response?.data?.message || "Login failed");
  }
};

export const register = async (data: RegisterData): Promise<AuthResponse> => {
  try {
    const response = await apiClient.post("/auth/register", data);
    return response.data;
  } catch (error: any) {
    throw new Error(error.response?.data?.message || "Registration failed");
  }
};

export const getCurrentUser = async (): Promise<User> => {
  try {
    const response = await apiClient.get("/auth/me");
    return response.data;
  } catch (error: any) {
    throw new Error(error.response?.data?.message || "Failed to get user data");
  }
};

export const refreshToken = async (): Promise<string> => {
  try {
    const response = await apiClient.post("/auth/refresh");
    return response.data.token;
  } catch (error: any) {
    throw new Error(error.response?.data?.message || "Token refresh failed");
  }
};

export const logout = async (): Promise<void> => {
  try {
    await apiClient.post("/auth/logout");
  } catch (error) {
    // Ignore logout errors - user is logging out anyway
    console.error("Logout error:", error);
  }
};

export const forgotPassword = async (email: string): Promise<void> => {
  try {
    await apiClient.post("/auth/forgot-password", { email });
  } catch (error: any) {
    throw new Error(
      error.response?.data?.message || "Failed to send reset email"
    );
  }
};

export const resetPassword = async (
  token: string,
  newPassword: string
): Promise<void> => {
  try {
    await apiClient.post("/auth/reset-password", { token, newPassword });
  } catch (error: any) {
    throw new Error(
      error.response?.data?.message || "Failed to reset password"
    );
  }
};

export const changePassword = async (
  currentPassword: string,
  newPassword: string
): Promise<void> => {
  try {
    await apiClient.post("/auth/change-password", {
      currentPassword,
      newPassword,
    });
  } catch (error: any) {
    throw new Error(
      error.response?.data?.message || "Failed to change password"
    );
  }
};

export const updateProfile = async (userData: Partial<User>): Promise<User> => {
  try {
    const response = await apiClient.put("/auth/profile", userData);
    return response.data;
  } catch (error: any) {
    throw new Error(
      error.response?.data?.message || "Failed to update profile"
    );
  }
};

export const verifyEmail = async (token: string): Promise<void> => {
  try {
    await apiClient.post("/auth/verify-email", { token });
  } catch (error: any) {
    throw new Error(
      error.response?.data?.message || "Email verification failed"
    );
  }
};

export const resendVerification = async (): Promise<void> => {
  try {
    await apiClient.post("/auth/resend-verification");
  } catch (error: any) {
    throw new Error(
      error.response?.data?.message || "Failed to resend verification"
    );
  }
};

export default apiClient;
