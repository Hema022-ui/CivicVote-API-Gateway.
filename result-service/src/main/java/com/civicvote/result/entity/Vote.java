package com.civicvote.result.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "vote")
public class Vote {

    @Id
    private Long id;

    private Long voterId;
    private Long electionId;
    private Long candidateId;

    public Long getId() {
        return id;
    }

    public Long getElectionId() {
        return electionId;
    }

    public Long getCandidateId() {
        return candidateId;
    }
}