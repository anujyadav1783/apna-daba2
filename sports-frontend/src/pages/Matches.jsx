import { useEffect, useState } from "react";
import api from "../api/axiosConfig";
import Navbar from "../components/Navbar";
import "../styles/Matches.css";

export default function Matches() {
  const [matches, setMatches] = useState([]);
  const [teams, setTeams] = useState([]);
  const [form, setForm] = useState({
    homeTeamId: "",
    awayTeamId: "",
    homeScore: 0,
    awayScore: 0,
  });

  useEffect(() => {
    fetchMatches();
    fetchTeams();
  }, []);

  const fetchMatches = async () => {
    try {
      const res = await api.get("/matches");
      setMatches(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  const fetchTeams = async () => {
    try {
      const res = await api.get("/teams");
      setTeams(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  const addMatch = async () => {
    if (!form.homeTeamId || !form.awayTeamId) {
      return alert("Please select both teams");
    }
    if (form.homeTeamId === form.awayTeamId) {
      return alert("A team cannot play against itself!");
    }
    try {
      await api.post("/matches", form);
      setForm({ homeTeamId: "", awayTeamId: "", homeScore: 0, awayScore: 0 });
      fetchMatches();
    } catch (err) {
      console.error(err);
    }
  };

  const updateScore = async (id, homeScore, awayScore) => {
    try {
      await api.put(`/matches/${id}`, { homeScore, awayScore });
      fetchMatches();
    } catch (err) {
      console.error(err);
    }
  };

  const deleteMatch = async (id) => {
    if (!window.confirm("Are you sure you want to delete this match?")) return;
    try {
      await api.delete(`/matches/${id}`);
      fetchMatches();
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <>
      <Navbar />
      <div className="matches-container">
        <h2 className="matches-title">Matches</h2>

        {/* Add new match form */}
        <div className="matches-form">
          <select
            value={form.homeTeamId}
            onChange={(e) => setForm({ ...form, homeTeamId: e.target.value })}
          >
            <option value="">Select Home Team</option>
            {teams.map((t) => (
              <option key={t.id} value={t.id}>
                {t.name}
              </option>
            ))}
          </select>

          <select
            value={form.awayTeamId}
            onChange={(e) => setForm({ ...form, awayTeamId: e.target.value })}
          >
            <option value="">Select Away Team</option>
            {teams.map((t) => (
              <option key={t.id} value={t.id}>
                {t.name}
              </option>
            ))}
          </select>

          <button onClick={addMatch}>Add Match</button>
        </div>

        {/* Matches list */}
        <ul className="matches-list">
          {matches.map((m) => (
            <li key={m.id} className="match-card">
              <h3>
                {m.homeTeam?.name} vs {m.awayTeam?.name}
              </h3>
              <p>
                {m.homeScore} - {m.awayScore}
              </p>

              <div className="match-actions">
                <button
                  onClick={() =>
                    updateScore(
                      m.id,
                      parseInt(prompt("Enter new home score", m.homeScore)),
                      parseInt(prompt("Enter new away score", m.awayScore))
                    )
                  }
                >
                  Update Score
                </button>
                <button
                  onClick={() => deleteMatch(m.id)}
                  className="delete-btn"
                >
                  Delete
                </button>
              </div>
            </li>
          ))}
        </ul>
      </div>
    </>
  );
}
