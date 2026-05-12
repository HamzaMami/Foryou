package com.gestionstocks.gestionstocks.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@ToString(exclude = {"motDePasse"})
@EqualsAndHashCode
public class Utilisateur {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "Le nom est obligatoire")
    @Column(length = 100, nullable = false)
    private String nom;

    @Email(message = "Email invalide")
    @NotEmpty(message = "L'email est obligatoire")
    @Column(unique = true, nullable = false)
    private String email;

    @NotEmpty(message = "Le mot de passe est obligatoire")
    @JsonIgnore   // ne jamais exposer le mot de passe dans les réponses JSON
    private String motDePasse;

    @Enumerated(EnumType.STRING)
    private Role role;

    public enum Role {
        ADMIN, GESTIONNAIRE, LECTEUR
    }
}