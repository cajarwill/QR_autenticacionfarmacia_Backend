package com.husj.farmacia.verificacion_cruzada.infraestructure.repositories;

import com.husj.farmacia.verificacion_cruzada.infraestructure.entities.MedEntity;
import com.husj.farmacia.verificacion_cruzada.infraestructure.entities.MedEntityId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MedRepository extends JpaRepository<MedEntity, MedEntityId> {
}
