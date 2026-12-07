package rouissiya.zouhair.virement_service.query.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import rouissiya.zouhair.common_api.enums.VirementEtat;
import rouissiya.zouhair.common_api.enums.VirementType;

import java.time.LocalDate;

@Entity
@Table(name = "virements")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Virement {

    @Id
    private String id;
    private String beneficiaryId;
    private String ribCompteDebite;
    private double montant;
    private String description;
    private LocalDate date;
    @Enumerated(EnumType.STRING)
    private VirementType type;
    @Enumerated(EnumType.STRING)
    private VirementEtat etat;
}
