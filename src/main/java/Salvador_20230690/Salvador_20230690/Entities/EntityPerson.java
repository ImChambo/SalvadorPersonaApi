package Salvador_20230690.Salvador_20230690.Entities;


import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Entity
@EqualsAndHashCode @Getter @Setter
@Table(name = "TBPERSON")
public class EntityPerson {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_person")
    @SequenceGenerator(name = "seq_person", sequenceName = "seq_person", allocationSize = 1)
    @Column(name = "PERSONID")
    private Long personId;
    @Column(name = "PERSONFIRSTNAME")
    private String personFirstname;

    @Column(name = "PERSONLASTNAME")
    private String personLastname;

    @Column(name = "PERSONBIRTH")
    private Date personBirth;

    @Column(name = "PERSONDNI")
    private String personDni;

    @Column(name = "PERSONADDRESS")
    private String personAddress;

    @Column(name = "PERSONEMAIL")
    private String personEmail;

    @Column(name = "PERSONPHONE")
    private String personPhone;

    @Column(name = "USERNAME")
    private String username;
}
