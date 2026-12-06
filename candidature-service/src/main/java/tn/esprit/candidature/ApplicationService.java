package tn.esprit.candidature;
import org.springframework.stereotype.Service; import org.springframework.http.HttpStatus; import org.springframework.web.server.ResponseStatusException; import java.time.LocalDate; import java.util.List;
@Service public class ApplicationService {
 private final ApplicationRepository repo; private final CandidatClient candidats; private final JobClient jobs;
 public ApplicationService(ApplicationRepository repo,CandidatClient candidats,JobClient jobs){this.repo=repo;this.candidats=candidats;this.jobs=jobs;}
 public Candidate candidate(Long id){return candidats.findById(id);}
 private ResponseStatusException error(HttpStatus status,String message){return new ResponseStatusException(status,message);}
 private Application find(Long id){return repo.findById(id).orElseThrow(()->error(HttpStatus.NOT_FOUND,"Candidature introuvable"));}
 private void validate(String motivation,LocalDate date){if(motivation==null||motivation.isBlank()||motivation.length()>4000)throw error(HttpStatus.BAD_REQUEST,"Motivation obligatoire (4000 caractères maximum)");if(date.isAfter(LocalDate.now()))throw error(HttpStatus.BAD_REQUEST,"Date future interdite");}
 public Application create(ApplicationRequest req){if(req.candidateId()==null||req.jobId()==null)throw error(HttpStatus.BAD_REQUEST,"Identifiants obligatoires"); candidats.findById(req.candidateId());JobDto job=jobs.findById(req.jobId());if(!Boolean.TRUE.equals(job.available()))throw error(HttpStatus.CONFLICT,"Job indisponible");if(repo.existsByCandidateIdAndJobId(req.candidateId(),req.jobId()))throw error(HttpStatus.CONFLICT,"Candidature déjà existante");LocalDate date=req.applicationDate()==null?LocalDate.now():req.applicationDate();validate(req.motivation(),date);Application a=new Application();a.candidateId=req.candidateId();a.jobId=req.jobId();a.motivation=req.motivation();a.applicationDate=date;return repo.saveAndFlush(a);}
 public List<Application> list(Long candidateId,Long jobId){return repo.findAll().stream().filter(a->candidateId==null||candidateId.equals(a.candidateId)).filter(a->jobId==null||jobId.equals(a.jobId)).toList();}
 public ApplicationDetail detail(Long id){Application a=find(id);return new ApplicationDetail(a.id,a.candidateId,a.jobId,a.motivation,a.applicationDate,candidats.findById(a.candidateId),jobs.findById(a.jobId));}
 public Application update(Long id,ApplicationRequest req){Application a=find(id);String m=req.motivation()==null?a.motivation:req.motivation();LocalDate d=req.applicationDate()==null?a.applicationDate:req.applicationDate();validate(m,d);a.motivation=m;a.applicationDate=d;return repo.save(a);}
 public void delete(Long id){repo.delete(find(id));}
}
