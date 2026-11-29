package com.civicvote.voting.service;

import com.civicvote.voting.entity.Vote;
import com.civicvote.voting.repository.VoteRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class VoteService {

    private final VoteRepository repository;

    public VoteService(VoteRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public Vote castVote(Vote vote) {

        if (repository.existsByVoterIdAndElectionId(
                vote.getVoterId(), vote.getElectionId())) {

            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Voter has already voted"
            );
        }

        return repository.save(vote);
    }
}