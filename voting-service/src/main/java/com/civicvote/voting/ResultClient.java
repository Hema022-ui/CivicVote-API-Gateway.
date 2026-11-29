package com.civicvote.voting;
import org.springframework.cloud.openfeign.FeignClient; import org.springframework.web.bind.annotation.*;
@FeignClient(name="result-service")
public interface ResultClient { @PostMapping("/results/recalculate/{electionId}") void recalculate(@PathVariable Long electionId); }