package com.husj.farmacia.verificacion_cruzada.infraestructure.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "medicamentos")
public class MedEntity {
    @EmbeddedId
    private MedEntityId id;
    private String barCode;
}
