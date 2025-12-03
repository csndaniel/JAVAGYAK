package hu.nje.f1beadando.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Eredmeny {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate datum;

    @ManyToOne
    @JoinColumn(name = "pilota_id")
    private Pilota pilota;

    private Integer helyezes;

    private String hiba;

    private String csapat;

    private String tipus;

    private String motor;

    public Eredmeny() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDatum() { return datum; }
    public void setDatum(LocalDate datum) { this.datum = datum; }

    public Pilota getPilota() { return pilota; }
    public void setPilota(Pilota pilota) { this.pilota = pilota; }

    public Integer getHelyezes() { return helyezes; }
    public void setHelyezes(Integer helyezes) { this.helyezes = helyezes; }

    public String getHiba() { return hiba; }
    public void setHiba(String hiba) { this.hiba = hiba; }

    public String getCsapat() { return csapat; }
    public void setCsapat(String csapat) { this.csapat = csapat; }

    public String getTipus() { return tipus; }
    public void setTipus(String tipus) { this.tipus = tipus; }

    public String getMotor() { return motor; }
    public void setMotor(String motor) { this.motor = motor; }
}
