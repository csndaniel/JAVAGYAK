package hu.nje.f1beadando.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.time.LocalDate;

@Entity
public class Pilota {

    @Id
    private Long id;

    private String nev;

    private char nem;

    private LocalDate szuldat;

    private String nemzet;

    public Pilota() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNev() { return nev; }
    public void setNev(String nev) { this.nev = nev; }

    public char getNem() { return nem; }
    public void setNem(char nem) { this.nem = nem; }

    public LocalDate getSzuldat() { return szuldat; }
    public void setSzuldat(LocalDate szuldat) { this.szuldat = szuldat; }

    public String getNemzet() { return nemzet; }
    public void setNemzet(String nemzet) { this.nemzet = nemzet; }
}
