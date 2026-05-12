package com.gestionstocks.gestionstocks.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@ToString(exclude = {"stocks", "mouvements"})
@EqualsAndHashCode(exclude = {"stocks", "mouvements"})
public class Entrepot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "Le nom est obligatoire")
    @Size(min = 2, max = 100)
    @Column(length = 100, nullable = false)
    private String nom;

    @NotEmpty(message = "L'adresse est obligatoire")
    @Column(length = 200, nullable = false)
    private String adresse;

    @Min(value = 1, message = "La capacité doit être positive")
    private int capacite;

    @JsonIgnore
    @OneToMany(mappedBy = "entrepot", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Stock> stocks = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "entrepot", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<MouvementStock> mouvements = new ArrayList<>();
}