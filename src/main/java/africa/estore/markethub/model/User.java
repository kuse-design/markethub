package africa.estore.markethub.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Getter
@Setter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String id;
    private String name;
    private String email;
    @OneToOne(mappedBy = "user")
    private Wallet wallet;
    private String password;
    private String phoneNumber;


}
