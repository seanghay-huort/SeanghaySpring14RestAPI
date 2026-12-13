package co.istad.restapi.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Set;
import java.util.UUID;

// POJO = Plain Old Java Object
@NoArgsConstructor
@Getter
@Setter
// Practice JPA
@Entity
@Table(name = "users")
public class User {
    @Id
    private UUID id;
    @Column(unique = true, nullable = false, length = 50)
    private String username;
    @Column(nullable = false)
    private String password;
    @Column(nullable = false, length = 50)
    private String fullName;
    @Column(nullable = false)
    private Boolean status;

    @OneToOne
    private Address address;

    @ManyToMany
    @JoinTable(
            name = "system_permissions",
            joinColumns = @JoinColumn(name = "user_id"),
            inverseJoinColumns = @JoinColumn(name = "role_id")
    )
    private Set<Role> roles;
}
