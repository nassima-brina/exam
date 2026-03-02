package org.example.entites;

import java.util.Date;
import javax.persistence.*;

@Entity
@Table(name = "Contrat")
public class Contrat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Enumerated(EnumType.ORDINAL)
    private StatutContrat statut;


    @Enumerated(EnumType.STRING)
    private StatutContrat statutString;


    @Temporal(TemporalType.DATE)
    private Date dateDebut;
    private Date dateFin;
    @ManyToOne
    @JoinColumn(name = "client", referencedColumnName = "id", insertable = false, updatable = false)
    private org.example.entites.Client client;
    @ManyToOne
    @JoinColumn(name = "assurance", referencedColumnName = "id", insertable = false, updatable = false)
    private Assurance assurance;

    public Contrat() {
    }

    public Contrat(StatutContrat statut, StatutContrat statutString, Date dateDebut, Date dateFin, org.example.entites.Client client, Assurance assurance) {
        this.statut = statut;
        this.statutString = statutString;
        this.dateDebut = dateDebut;
        this.dateFin = dateFin;
        this.client = client;
        this.assurance = assurance;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Assurance getAssurance() {
        return assurance;
    }

    public void setAssurance(Assurance assurance) {
        this.assurance = assurance;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Date getDateFin() {
        return dateFin;
    }

    public void setDateFin(Date dateFin) {
        this.dateFin = dateFin;
    }

    public Date getDateDebut() {
        return dateDebut;
    }

    public void setDateDebut(Date dateDebut) {
        this.dateDebut = dateDebut;
    }

    public StatutContrat getStatutString() {
        return statutString;
    }

    public void setStatutString(StatutContrat statutString) {
        this.statutString = statutString;
    }

    public StatutContrat getStatut() {
        return statut;
    }

    public void setStatut(StatutContrat statut) {
        this.statut = statut;
    }
}