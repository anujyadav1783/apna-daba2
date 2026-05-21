package com.example.sports.controller;

import com.example.sports.dto.TeamDTO;
import com.example.sports.model.Team;
import com.example.sports.repository.TeamRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/teams")
public class TeamController {
    private final TeamRepository repo;

    public TeamController(TeamRepository r) {
        this.repo = r;
    }

    // ✅ Create new team
    @PostMapping
    public ResponseEntity<TeamDTO> create(@RequestBody Team t) {
        if (t.getName() == null || t.getName().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        Team saved = repo.save(t);
        return ResponseEntity.ok(new TeamDTO(saved.getId(), saved.getName(), saved.getCity()));
    }

    // ✅ Get all teams
    @GetMapping
    public List<TeamDTO> all() {
        return repo.findAll().stream()
                .map(t -> new TeamDTO(t.getId(), t.getName(), t.getCity()))
                .collect(Collectors.toList());
    }

    // ✅ Get by id
    @GetMapping("/{id}")
    public ResponseEntity<TeamDTO> get(@PathVariable Long id) {
        return repo.findById(id)
                .map(t -> ResponseEntity.ok(new TeamDTO(t.getId(), t.getName(), t.getCity())))
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Search by name
    @GetMapping("/search/name/{name}")
    public List<TeamDTO> searchByName(@PathVariable String name) {
        return repo.findByNameContainingIgnoreCase(name).stream()
                .map(t -> new TeamDTO(t.getId(), t.getName(), t.getCity()))
                .collect(Collectors.toList());
    }

    // ✅ Search by city
    @GetMapping("/search/city/{city}")
    public List<TeamDTO> searchByCity(@PathVariable String city) {
        return repo.findByCityContainingIgnoreCase(city).stream()
                .map(t -> new TeamDTO(t.getId(), t.getName(), t.getCity()))
                .collect(Collectors.toList());
    }

    // ✅ Update
    @PutMapping("/{id}")
    public ResponseEntity<TeamDTO> update(@PathVariable Long id, @RequestBody Team t) {
        return repo.findById(id)
                .map(existing -> {
                    existing.setName(t.getName());
                    existing.setCity(t.getCity());
                    Team saved = repo.save(existing);
                    return ResponseEntity.ok(new TeamDTO(saved.getId(), saved.getName(), saved.getCity()));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // ✅ Delete
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        if (repo.existsById(id)) {
            repo.deleteById(id);
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
