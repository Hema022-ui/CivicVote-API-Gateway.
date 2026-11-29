
package com.civicvote.voting.controller;
import com.civicvote.voting.controller.VoteRequest;
import com.civicvote.voting.entity.Vote;
import com.civicvote.voting.service.VoteService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/votes")
@CrossOrigin(origins = "*")
public class VoteController {

    private final VoteService service;

    public VoteController(VoteService service) {
        this.service = service;
    }

    @PostMapping("/cast")
    public ResponseEntity<Vote> castVote(
            @RequestBody VoteRequest request) {

        Vote vote = new Vote(
            request.voterId(),
            request.electionId(),
            request.candidateId()
        );

        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(service.castVote(vote));
    }
}
