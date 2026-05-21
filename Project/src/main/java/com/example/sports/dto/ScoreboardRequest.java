package com.example.sports.dto;

public class ScoreboardRequest {
    private Long matchId;
    private String summary;

    public Long getMatchId() { return matchId; }
    public void setMatchId(Long matchId) { this.matchId = matchId; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
}
