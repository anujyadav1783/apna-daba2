import { useState } from "react";
import { useNavigate } from "react-router-dom";
import api from "../api/axiosConfig";
import "../styles/Auth.css"; // external css

export default function Auth() {
  const [isLogin, setIsLogin] = useState(true);
  const [form, setForm] = useState({ username: "", password: "" });
  const navigate = useNavigate();

  const submit = async (e) => {
    e.preventDefault();
    try {
      const endpoint = isLogin ? "/auth/login" : "/auth/register";
      const res = await api.post(endpoint, form);

      if (isLogin) {
        // Save token so axios interceptor can attach it automatically
        localStorage.setItem("token", res.data);

        // Optionally save username if you want to show it later
        localStorage.setItem("username", form.username);

        // Go to teams page after login
        navigate("/teams");
      } else {
        alert("✅ Registration successful, you can now login!");
        setIsLogin(true);
        setForm({ username: "", password: "" }); // reset form
      }
    } catch (err) {
      const msg = err.response?.data || err.message || "Something went wrong";
      alert("❌ Failed: " + msg);
    }
  };

  return (
    <div className="auth-container">
      <div className="auth-card">
        <h2 className="auth-title">{isLogin ? "Login" : "Register"}</h2>

        <form onSubmit={submit} className="auth-form">
          <input
            type="text"
            placeholder="Username"
            value={form.username}
            onChange={(e) => setForm({ ...form, username: e.target.value })}
            className="auth-input"
            required
          />
          <input
            type="password"
            placeholder="Password"
            value={form.password}
            onChange={(e) => setForm({ ...form, password: e.target.value })}
            className="auth-input"
            required
          />
          <button type="submit" className="auth-button">
            {isLogin ? "Login" : "Register"}
          </button>
        </form>

        <div className="auth-switch">
          {isLogin ? "No account?" : "Already registered?"}{" "}
          <button
            type="button"
            className="auth-toggle"
            onClick={() => setIsLogin(!isLogin)}
          >
            {isLogin ? "Register here" : "Login here"}
          </button>
        </div>
      </div>
    </div>
  );
}
