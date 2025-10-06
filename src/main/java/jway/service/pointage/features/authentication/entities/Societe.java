package jway.service.pointage.features.authentication.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "jw_societe")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Societe {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SOCIETE_ID")
    private Long societeId;

    @Column(name = "SOCIETE_NOM")
    private String societeNom;

    @Column(name = "SOCIETE_ADDRESS")
    private String societeAddress;

    @Column(name = "SOCIETE_TOWN")
    private String societeTown;

    @Column(name = "SOCIETE_ZIP")
    private String societeZip;

    @Column(name = "SOCIETE_PAYS")
    private String societePays;

    @Column(name = "SOCIETE_MONNAIE")
    private String societeMonnaie;
}
