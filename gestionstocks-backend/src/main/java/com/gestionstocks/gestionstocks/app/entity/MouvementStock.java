package com.gestionstocks.gestionstocks.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@ToString(exclude = {"produit", "entrepot", "utilisateur"})
@EqualsAndHashCode(exclude = {"produit", "entrepot", "utilisateur"})
public class MouvementStock {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Le type est obligatoire")
    @Enumerated(EnumType.STRING)
    private TypeMouvement type;

    @Min(value = 1, message = "La quantité doit être >= 1")
    private int quantite;

    private LocalDate date;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "produit_id", nullable = false)
    @JsonIgnoreProperties({"stocks", "mouvements"})
    private Produit produit;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "entrepot_id", nullable = false)
    @JsonIgnoreProperties({"stocks", "mouvements"})
    private Entrepot entrepot;

    // nullable — le frontend n'envoie pas d'utilisateur
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "utilisateur_id", nullable = true)
    @JsonIgnoreProperties({"motDePasse"})
    private Utilisateur utilisateur;

    public enum TypeMouvement {
        ENTREE, SORTIE
    }
}