package com.gestionstocks.gestionstocks.app.entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@ToString(exclude = {"stock"})
@EqualsAndHashCode(exclude = {"stock"})
public class Alerte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 255)
    private String message;

    private boolean resolue = false;

    private LocalDate dateCreation;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "stock_id", nullable = false)
    @JsonIgnoreProperties({"alertes"})   // évite la boucle Alerte → Stock → alertes
    private Stock stock;
}