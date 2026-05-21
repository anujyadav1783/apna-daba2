import { useEffect, useState } from "react";
import api from "../api/axiosConfig";
import Navbar from "../components/Navbar";
import "../styles/Scoreboard.css";

export default function Scoreboard() {
  const [scoreboards, setScoreboards] = useState([]);
  const [matches, setMatches] = useState([]);
  const [matchId, setMatchId] = useState("");
  const [summary, setSummary] = useState("");

  useEffect(() => {
    fetchScoreboards();
    fetchMatches();
  }, []);

  const fetchScoreboards = async () => {
    try {
      const res = await api.get("/scoreboards");
      setScoreboards(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  const fetchMatches = async () => {
    try {
      const res = await api.get("/matches");
      setMatches(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  const addScoreboard = async () => {
    if (!matchId || !summary) return alert("Select match and enter summary");
    try {
      await api.post("/scoreboards", { matchId, summary });
      setMatchId("");
      setSummary("");
      fetchScoreboards();
    } catch (err) {
      console.error(err);
    }
  };

  const updateScoreboard = async (id, newSummary) => {
    try {
      await api.put(`/scoreboards/${id}`, { matchId, summary: newSummary });
      fetchScoreboards();
    } catch (err) {
      console.error(err);
    }
  };

  const deleteScoreboard = async (id) => {
    try {
      await api.delete(`/scoreboards/${id}`);
      fetchScoreboards();
    } catch (err) {
      console.error(err);
    }
  };

  return (
    <>
      <Navbar />
      <div className="scoreboard-container">
        <h2 className="scoreboard-title">Scoreboards</h2>

        <div className="scoreboard-form">
          <select value={matchId} onChange={(e) => setMatchId(e.target.value)}>
            <option value="">Select Match</option>
            {matches.map((m) => (
              <option key={m.id} value={m.id}>
                {m.homeTeam?.name} vs {m.awayTeam?.name}
              </option>
            ))}
          </select>
          <input
            type="text"
            placeholder="Summary"
            value={summary}
            onChange={(e) => setSummary(e.target.value)}
          />
          <button onClick={addScoreboard}>Add Scoreboard</button>
        </div>

        <ul className="scoreboard-list">
          {scoreboards.map((sb) => (
            <li key={sb.id} className="scoreboard-card">
              <h3>
                {sb.match?.homeTeam?.name} vs {sb.match?.awayTeam?.name}
              </h3>
              <p>{sb.summary}</p>
              <div className="scoreboard-actions">
                <button
                  onClick={() => {
                    const newSummary = prompt(
                      "Enter new summary:",
                      sb.summary
                    );
                    if (newSummary) updateScoreboard(sb.id, newSummary);
                  }}
                >
                  Edit
                </button>
                <button onClick={() => deleteScoreboard(sb.id)}>Delete</button>
              </div>
            </li>
          ))}
        </ul>
      </div>
    </>
  );
}
