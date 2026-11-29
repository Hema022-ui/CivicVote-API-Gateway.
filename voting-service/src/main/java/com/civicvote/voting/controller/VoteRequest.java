package com.civicvote.voting.controller;

public record VoteRequest(
    Long voterId,
    Long electionId,
    Long candidateId
) {}