package com.pedrorodrigo.library.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.pedrorodrigo.library.entity.enums.Role;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tb_user")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @NotBlank(message = "The user need a name")
    @Column(nullable = false, length = 100)
    private String name;

    @NotBlank(message = "The user need a cpf")
    @Column(unique = true, nullable = false, length = 11)
    private String cpf;

    @NotBlank(message = "The user need an email")
    @Email(message = "Invalid email format")
    @Column(unique = true, nullable = false, length = 80)
    private String email;

    @NotBlank(message = "The user need a password")
    @Column(nullable = false)
    @Size(min = 8, message = "Password must have at least 8 characters")
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @JsonIgnore
    @OneToMany(mappedBy = "user", fetch = FetchType.LAZY)
    private List<Loan> loans;
}
