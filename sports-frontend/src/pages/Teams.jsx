import { useEffect, useState } from "react";
import api from "../api/axiosConfig";
import Navbar from "../components/Navbar";
import "../styles/Teams.css";

export default function Teams() {
  const [teams, setTeams] = useState([]);
  const [name, setName] = useState("");
  const [city, setCity] = useState("");

  useEffect(() => {
    fetchTeams();
  }, []);

  const fetchTeams = async () => {
    try {
      const res = await api.get("/teams");
      setTeams(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  const addTeam = async () => {
    if (!name || !city) return alert("Please enter team name and city");
    try {
      await api.post("/teams", { name, city });
      setName("");
      setCity("");
      fetchTeams();
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <>
      <Navbar />
      <div className="teams-container">
        <h2 className="teams-title">Teams</h2>
        <div className="teams-form">
          <input
            type="text"
            placeholder="Team name"
            value={name}
            onChange={(e) => setName(e.target.value)}
          />
          <input
            type="text"
            placeholder="City"
            value={city}
            onChange={(e) => setCity(e.target.value)}
          />
          <button onClick={addTeam}>Add Team</button>
        </div>
        <ul className="teams-list">
          {teams.map((t) => (
            <li key={t.id} className="team-card">
              <h3>{t.name}</h3>
              <p>{t.city}</p>
            </li>
          ))}
        </ul>
      </div>
    </>
  );
}
