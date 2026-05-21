package com.example.sports.repository;

import com.example.sports.model.MatchHistory;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MatchHistoryMongoRepository extends MongoRepository<MatchHistory, String> {
}