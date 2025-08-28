package com.husj.farmacia.verificacion_cruzada.infraestructure.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "medicamentos")
public class MedEntity {
    @EmbeddedId
    private MedEntityId id;
    private String barCode;

    public MedEntity() {}

    public MedEntity(MedEntityId id, String barCode) {
        this.id = id;
        this.barCode = barCode;
    }

    public MedEntityId getId() { return id; }
    public void setId(MedEntityId id) { this.id = id; }

    public String getBarCode() { return barCode; }
    public void setBarCode(String barCode) { this.barCode = barCode; }
}
