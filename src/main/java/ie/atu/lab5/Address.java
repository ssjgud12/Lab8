package ie.atu.lab5;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name ="addresses")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Address
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String country;

    @NotBlank
    private String eircode;

    public Address(String country, String eircode)
    {
        this.country = country;
        this.eircode = eircode;
    }
}
