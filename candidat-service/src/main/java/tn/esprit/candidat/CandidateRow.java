package tn.esprit.candidat;
import jakarta.persistence.*;
@Entity public class CandidateRow { @Id public Long id; public String firstname,lastname,email,street,houseNumber,zipCode; public Long addressId; public CandidateRow(){} public CandidateRow(Long id,String f,String l,String e,String s,String h,String z){this.id=id;firstname=f;lastname=l;email=e;street=s;houseNumber=h;zipCode=z;addressId=id;} }
