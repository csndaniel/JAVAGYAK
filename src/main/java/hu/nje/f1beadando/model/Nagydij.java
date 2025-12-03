package hu.nje.f1beadando.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Nagydij {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate datum;

    private String nev;

    private String helyszin;

    public Nagydij() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDatum() { return datum; }
    public void setDatum(LocalDate datum) { this.datum = datum; }

    public String getNev() { return nev; }
    public void setNev(String nev) { this.nev = nev; }

    public String getHelyszin() { return helyszin; }
    public void setHelyszin(String helyszin) { this.helyszin = helyszin; }
}
