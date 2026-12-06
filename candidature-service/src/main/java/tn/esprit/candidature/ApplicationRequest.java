package tn.esprit.candidature;
public record ApplicationRequest(Long candidateId,Long jobId,String motivation,java.time.LocalDate applicationDate) {}
