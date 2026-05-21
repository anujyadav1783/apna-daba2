package com.example.sports.model;
import jakarta.persistence.*; import java.util.*;
@Entity
public class Team {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private String name; private String city;
 @OneToMany(mappedBy="homeTeam") private Set<Match> homeMatches = new HashSet<>();
 @OneToMany(mappedBy="awayTeam") private Set<Match> awayMatches = new HashSet<>();
 public Long getId(){return id;} public void setId(Long id){this.id=id;}
 public String getName(){return name;} public void setName(String n){this.name=n;}
 public String getCity(){return city;} public void setCity(String c){this.city=c;}
}
