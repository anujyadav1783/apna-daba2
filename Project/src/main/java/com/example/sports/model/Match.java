package com.example.sports.model;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity
public class Match {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne private Team homeTeam; @ManyToOne private Team awayTeam;
 private LocalDateTime startTime; private Integer homeScore; private Integer awayScore;
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public Team getHomeTeam(){return homeTeam;} public void setHomeTeam(Team t){this.homeTeam=t;}
 public Team getAwayTeam(){return awayTeam;} public void setAwayTeam(Team t){this.awayTeam=t;}
 public LocalDateTime getStartTime(){return startTime;} public void setStartTime(LocalDateTime s){this.startTime=s;}
 public Integer getHomeScore(){return homeScore;} public void setHomeScore(Integer s){this.homeScore=s;}
 public Integer getAwayScore(){return awayScore;} public void setAwayScore(Integer s){this.awayScore=s;}
}
