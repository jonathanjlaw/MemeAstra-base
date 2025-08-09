package com.example.MemeAstra.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.MemeAstra.model.Leaderboard;

import java.util.Optional;

public interface LeaderboardRepository extends JpaRepository<Leaderboard, Long> {
    // Method to find a leaderboard entry by postId
    Optional<Leaderboard> findByPostId(Long postId);
}
