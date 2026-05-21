package com.example.sports.controller;

import com.example.sports.model.Scoreboard;
import com.example.sports.dto.ScoreboardRequest;
import com.example.sports.model.Match;
import com.example.sports.repository.ScoreboardRepository;
import com.example.sports.repository.MatchRepository;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/scoreboards")
public class ScoreboardController {

    private final ScoreboardRepository scoreboardRepository;
    private final MatchRepository matchRepository;

    public ScoreboardController(ScoreboardRepository scoreboardRepository, MatchRepository matchRepository) {
        this.scoreboardRepository = scoreboardRepository;
        this.matchRepository = matchRepository;
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody ScoreboardRequest request) {
        Match match = matchRepository.findById(request.getMatchId()).orElse(null);
        if (match == null) {
            return ResponseEntity.badRequest().body("Invalid match ID");
        }

        Scoreboard sb = new Scoreboard();
        sb.setMatch(match);
        sb.setSummary(request.getSummary());
        return ResponseEntity.ok(scoreboardRepository.save(sb));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ScoreboardRequest request) {
        return scoreboardRepository.findById(id).map(sb -> {
            sb.setSummary(request.getSummary());
            return ResponseEntity.ok(scoreboardRepository.save(sb));
        }).orElse(ResponseEntity.notFound().build());
    }


    @GetMapping
    public List<Scoreboard> all() {
        return scoreboardRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Scoreboard> get(@PathVariable Long id) {
        return scoreboardRepository.findById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (scoreboardRepository.existsById(id)) {
            scoreboardRepository.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
