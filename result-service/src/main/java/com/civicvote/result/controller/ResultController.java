
package com.civicvote.result.controller;

import com.civicvote.result.repository.VoteRepository;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/results")
@CrossOrigin(origins = "*")
public class ResultController {

    private final VoteRepository repository;

    public ResultController(VoteRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/{electionId}")
    public Map<Long, Long> getResults(
            @PathVariable Long electionId) {

        List<Object[]> results =
                repository.countVotes(electionId);

        Map<Long, Long> result = new LinkedHashMap<>();

        for (Object[] row : results) {
            result.put(
                ((Number) row[0]).longValue(),
                ((Number) row[1]).longValue()
            );
        }

        return result;
    }

    @GetMapping("/test")
    public String test() {
        return "Result Service is working";
    }
}
