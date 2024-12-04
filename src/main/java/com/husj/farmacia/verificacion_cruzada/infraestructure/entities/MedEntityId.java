package com.husj.farmacia.verificacion_cruzada.infraestructure.entities;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Embeddable
public class MedEntityId implements Serializable {
    private Integer id;
    private String lote;
    private String codigo;


    // hashCode y equals deben ser implementados para que JPA funcione correctamente
    @Override
    public int hashCode() {
        return id.hashCode() + lote.hashCode() + codigo.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        MedEntityId that = (MedEntityId) obj;
        return id.equals(that.id) && lote.equals(that.lote) && codigo.equals(that.codigo);
    }
}
