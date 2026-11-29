package com.civicvote.result.repository;

import com.civicvote.result.entity.Vote;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface VoteRepository extends JpaRepository<Vote, Long> {

    @Query("SELECT v.candidateId, COUNT(v.id) FROM Vote v " +
           "WHERE v.electionId = :electionId " +
           "GROUP BY v.candidateId")
    List<Object[]> countVotes(@Param("electionId") Long electionId);
}