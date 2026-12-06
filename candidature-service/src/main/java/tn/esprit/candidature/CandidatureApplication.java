package tn.esprit.candidature;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@SpringBootApplication
@org.springframework.cloud.openfeign.EnableFeignClients
@org.springframework.cloud.client.discovery.EnableDiscoveryClient
public class CandidatureApplication { public static void main(String[] args) { SpringApplication.run(CandidatureApplication.class,args); } }
