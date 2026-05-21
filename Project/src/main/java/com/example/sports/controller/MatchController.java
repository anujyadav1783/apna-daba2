package com.example.sports.controller;

import com.example.sports.dto.MatchRequest;
import com.example.sports.model.Match;
import com.example.sports.model.Team;
import com.example.sports.repository.MatchRepository;
import com.example.sports.repository.TeamRepository;
import com.example.sports.repository.MatchHistoryMongoRepository;
import com.example.sports.model.MatchHistory;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/matches")
public class MatchController {

    private final MatchRepository matchRepository;
    private final TeamRepository teamRepository;
    private final MatchHistoryMongoRepository historyRepo;

    public MatchController(MatchRepository matchRepository, 
                           TeamRepository teamRepository,
                           MatchHistoryMongoRepository historyRepo) {
        this.matchRepository = matchRepository;
        this.teamRepository = teamRepository;
        this.historyRepo = historyRepo;
    }

    @PostMapping
    public ResponseEntity<?> createMatch(@RequestBody MatchRequest request) {
        Team home = teamRepository.findById(request.getHomeTeamId()).orElse(null);
        Team away = teamRepository.findById(request.getAwayTeamId()).orElse(null);
        if (home == null || away == null) {
            return ResponseEntity.badRequest().body("Invalid team IDs");
        }

        Match match = new Match();
        match.setHomeTeam(home);
        match.setAwayTeam(away);
        match.setStartTime(LocalDateTime.now());
        match.setHomeScore(request.getHomeScore() != null ? request.getHomeScore() : 0);
        match.setAwayScore(request.getAwayScore() != null ? request.getAwayScore() : 0);

        Match saved = matchRepository.save(match);

        // Save to MongoDB
        MatchHistory history = new MatchHistory();
        history.setMatchId(saved.getId());
        history.setHomeTeamName(home.getName());
        history.setAwayTeamName(away.getName());
        history.setHomeScore(saved.getHomeScore());
        history.setAwayScore(saved.getAwayScore());
        history.setPlayedAt(LocalDateTime.now());
        historyRepo.save(history);

        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateMatch(@PathVariable Long id, @RequestBody MatchRequest request) {
        return matchRepository.findById(id).map(match -> {
            match.setHomeScore(request.getHomeScore());
            match.setAwayScore(request.getAwayScore());
            Match updated = matchRepository.save(match);

            // Save update in Mongo history
            MatchHistory history = new MatchHistory();
            history.setMatchId(updated.getId());
            history.setHomeTeamName(updated.getHomeTeam().getName());
            history.setAwayTeamName(updated.getAwayTeam().getName());
            history.setHomeScore(updated.getHomeScore());
            history.setAwayScore(updated.getAwayScore());
            history.setPlayedAt(LocalDateTime.now());
            historyRepo.save(history);

            return ResponseEntity.ok(updated);
        }).orElse(ResponseEntity.notFound().build());
    }


    @GetMapping
    public List<Match> allMatches() {
        return matchRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Match> getMatch(@PathVariable Long id) {
        return matchRepository.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMatch(@PathVariable Long id) {
        if (matchRepository.existsById(id)) {
            matchRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
