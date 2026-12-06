package tn.esprit.job;
import org.springframework.web.bind.annotation.*; import org.springframework.web.server.ResponseStatusException; import org.springframework.http.HttpStatus; import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.Bean; import java.time.LocalDate;
@RestController @RequestMapping("/api/jobs") public class JobController { private final JobRepository repo; public JobController(JobRepository repo){this.repo=repo;}
 @GetMapping public java.util.List<Job> all(){return repo.findAll();}
 @GetMapping("/{id}") public Job find(@PathVariable("id") Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 @PatchMapping("/{id}/availability") public Job availability(@PathVariable("id") Long id,@RequestParam("available") boolean available){Job j=find(id);j.available=available;return repo.save(j);}
 @Bean CommandLineRunner seedJobs(){return args->{if(!repo.existsById(1L))repo.save(new Job(1L,"Développeur Java","Développement Spring Boot",true,LocalDate.of(2026,12,1)));if(!repo.existsById(2L))repo.save(new Job(2L,"Data Analyst","Analyse de données",true,LocalDate.of(2026,12,2)));};}
}
