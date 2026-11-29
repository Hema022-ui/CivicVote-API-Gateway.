package com.civicvote.election;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
public class Election {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long electionId;
 private String title; private LocalDateTime startDate; private LocalDateTime endDate;
 public Election(){} public Long getElectionId(){return electionId;} public String getTitle(){return title;} public void setTitle(String v){title=v;} public LocalDateTime getStartDate(){return startDate;} public void setStartDate(LocalDateTime v){startDate=v;} public LocalDateTime getEndDate(){return endDate;} public void setEndDate(LocalDateTime v){endDate=v;}
}