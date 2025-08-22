package Salvador_20230690.Salvador_20230690.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

@Getter @Setter @EqualsAndHashCode @ToString
public class DTOPerson {

    private Long personId;
    @NotBlank(message = "El nombre no puede estar vacio")
    private String personFirstname;

    @NotBlank(message = "El apellido no puede estar vacio")
    private String personLastname;

    private Date personBirth;

    @NotBlank(message = "El dni no puede estar vacio")
    private String personDni;

    @NotBlank(message = "La direccion no puede estar vacia")
    private String personAddress;

    @NotBlank(message = "El email no puede estar vacio")
    private String personEmail;


    @NotBlank(message = "El numero de telefono no puede estar vacio")
    private String personPhone;

    @NotBlank(message = "El usuario no puede estar vacio")
    private String username;

}
