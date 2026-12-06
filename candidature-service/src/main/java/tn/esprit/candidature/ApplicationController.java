package tn.esprit.candidature;
import org.springframework.web.bind.annotation.*; import org.springframework.http.HttpStatus; import java.util.List;
@RestController @RequestMapping("/mic3/candidature") public class ApplicationController {private final ApplicationService service; public ApplicationController(ApplicationService service){this.service=service;}
 @GetMapping("/candidat/{id}") public Candidate candidate(@PathVariable("id") Long id){return service.candidate(id);}
 @GetMapping("/applications") public List<Application> list(@RequestParam(value="candidateId",required=false) Long candidateId,@RequestParam(value="jobId",required=false) Long jobId){return service.list(candidateId,jobId);}
 @GetMapping("/applications/{id}") public ApplicationDetail detail(@PathVariable("id") Long id){return service.detail(id);}
 @PostMapping("/applications") @ResponseStatus(HttpStatus.CREATED) public Application create(@RequestBody ApplicationRequest req){return service.create(req);}
 @PutMapping("/applications/{id}") public Application update(@PathVariable("id") Long id,@RequestBody ApplicationRequest req){return service.update(id,req);}
 @DeleteMapping("/applications/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable("id") Long id){service.delete(id);}
}
