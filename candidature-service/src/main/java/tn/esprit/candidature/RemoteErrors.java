package tn.esprit.candidature;
import org.springframework.web.bind.annotation.*; import org.springframework.http.*; import org.springframework.dao.DataIntegrityViolationException; import feign.FeignException; import feign.codec.DecodeException; import java.util.Map;
@RestControllerAdvice public class RemoteErrors {
 @ExceptionHandler(DecodeException.class) public ResponseEntity<Map<String,String>> decode(DecodeException e){return response(HttpStatus.BAD_GATEWAY,"Réponse distante illisible");}
 @ExceptionHandler(FeignException.class) public ResponseEntity<Map<String,String>> feign(FeignException e){return e.status()==404?response(HttpStatus.NOT_FOUND,"Candidat ou job introuvable"):response(HttpStatus.SERVICE_UNAVAILABLE,"Service distant indisponible");}
 @ExceptionHandler(DataIntegrityViolationException.class) public ResponseEntity<Map<String,String>> conflict(DataIntegrityViolationException e){return response(HttpStatus.CONFLICT,"Contrainte d’intégrité violée");}
 private ResponseEntity<Map<String,String>> response(HttpStatus status,String message){return ResponseEntity.status(status).body(Map.of("message",message));}
}
