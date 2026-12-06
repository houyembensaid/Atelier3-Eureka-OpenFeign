package tn.esprit.job;
import jakarta.persistence.*; import java.time.LocalDate;
@Entity @Table(name="jobs") public class Job { @Id public Long id; public String name,description; public boolean available; public LocalDate date; public Job(){} public Job(Long id,String name,String description,boolean available,LocalDate date){this.id=id;this.name=name;this.description=description;this.available=available;this.date=date;} }
