package com.generation.hospital.model.entities;

import com.generation.hospital.enums.Sesso;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
public class Paziente
{
    @Id
    private Long id_paziente;
    @NotBlank @NotNull
    private String nome, cognome;
    @PastOrPresent
    private LocalDate dataDiNascita;

    private Sesso sesso;

    @Pattern(regexp = "^[A-Z]{6}[0-9]{2}(?:0[1-9]1[0-2])(?:0[1-9]12][0-9]3[01]4[1-9]5[0-9]6[0-9]7[0-1])A-Z][0-9]{3}[A-Z]$",
            message = "codice fiscale non valido")
    private String CF;

    private
}
