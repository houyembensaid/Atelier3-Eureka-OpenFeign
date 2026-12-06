package tn.esprit.candidat;
import org.springframework.web.bind.annotation.*; import org.springframework.web.server.ResponseStatusException; import org.springframework.http.HttpStatus; import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.Bean;
@RestController @RequestMapping("/mic1/candidates") public class CandidateController {
 public record Address(Long id,String street,String houseNumber,String zipCode,Long candidateId) {} public record Candidate(Long id,String firstname,String lastname,String email,Address address) {}
 private final CandidateRepository repo; public CandidateController(CandidateRepository repo){this.repo=repo;}
 private Candidate dto(CandidateRow c){return new Candidate(c.id,c.firstname,c.lastname,c.email,new Address(c.addressId,c.street,c.houseNumber,c.zipCode,c.id));}
 @GetMapping("/{id}") public Candidate find(@PathVariable("id") Long id){return dto(repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND)));}
 @GetMapping public java.util.List<Candidate> all(){return repo.findAll().stream().map(this::dto).toList();}
 @Bean CommandLineRunner seedCandidates(){return args->{if(!repo.existsById(1L))repo.save(new CandidateRow(1L,"Badia","Abouhdid","badia@example.com","Avenue Habib Bourguiba","12B","1001"));if(!repo.existsById(2L))repo.save(new CandidateRow(2L,"Amine","Trabelsi","amine@example.com","Tunis","10","1000"));};}
}
