import { Link, useNavigate } from "react-router-dom";
import "../styles/Navbar.css";

export default function Navbar() {
  const navigate = useNavigate();

  const logout = () => {
    localStorage.removeItem("token");
    localStorage.removeItem("username");
    navigate("/auth");
  };

  return (
    <nav className="navbar">
      <div className="navbar-logo">🏆 Sports Manager</div>
      <ul className="navbar-links">
        <li><Link to="/teams">Teams</Link></li>
        <li><Link to="/matches">Matches</Link></li>
        <li><Link to="/scoreboard">Scoreboard</Link></li>
      </ul>
      <button onClick={logout} className="logout-btn">Logout</button>
    </nav>
  );
}
