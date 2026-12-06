package tn.esprit.candidature;
public record ApplicationDetail(Long id,Long candidateId,Long jobId,String motivation,java.time.LocalDate applicationDate,Candidate candidate,JobDto job) {}
