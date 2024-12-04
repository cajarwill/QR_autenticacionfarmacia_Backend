package com.husj.farmacia.verificacion_cruzada.infraestructure.input.Meds;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MedRequestDTO {
    private String code;
    private String medicament;
    private int type;
    private String barCode;
    private int undMedida;
    private String concentration;
    private LocalDateTime expirationDate;
    private int expirationDays;
    private int manufacter;
    private String presentation;
    private int mezcla;
    private String activeSubstance;

}
