package tn.esprit.candidature;
import org.springframework.data.jpa.repository.JpaRepository; public interface ApplicationRepository extends JpaRepository<Application,Long>{ boolean existsByCandidateIdAndJobId(Long candidateId,Long jobId); }
