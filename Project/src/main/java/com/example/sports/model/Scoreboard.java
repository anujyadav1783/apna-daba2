package com.example.sports.model;
import jakarta.persistence.*;
@Entity
public class Scoreboard {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @OneToOne private Match match; private String summary;
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public Match getMatch(){return match;} public void setMatch(Match m){this.match=m;}
 public String getSummary(){return summary;} public void setSummary(String s){this.summary=s;}
}
