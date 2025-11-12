package com.generation.hospital.model.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class CampioniBiologici
{
    @Id
    private Long id;

}
