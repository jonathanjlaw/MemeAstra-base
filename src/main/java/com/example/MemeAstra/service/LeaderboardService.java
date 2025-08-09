package com.example.MemeAstra.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.MemeAstra.model.Leaderboard;
import com.example.MemeAstra.repo.LeaderboardRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LeaderboardService {

    @Autowired
    private LeaderboardRepository leaderboardRepository;

    /**
     * Retrieves the top 10 posts based on the number of likes.
     * return a list of the top 10 posts with the highest like counts.
     */


    // Return a list of top 10 most liked memes
    public List<Leaderboard> getTop10Posts() {
        // Fetch entries, sorted by the number of likes in descending order
        List<Leaderboard> topPosts = leaderboardRepository.findAll(Sort.by(Sort.Direction.DESC, "likesCount"))
                .stream() // convert list into a stream abstraction
                          // https://docs.oracle.com/javase/8/docs/api/java/util/stream/Stream.html
                .limit(10)
                .collect(Collectors.toList());
        System.out.println("Top Posts Size: " + topPosts.size());
        
        return topPosts;
    }
}