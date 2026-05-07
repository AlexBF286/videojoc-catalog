package videogames.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Videojoc {
    private String id;
    private String estat;
    private String titol;
    private String desenvolupador;
    private double preu;
    private List<String> plataformes = new ArrayList<>();
    private int anyLlançament;

    public Videojoc() {
    }

    public Videojoc(String id, String estat, String titol, String desenvolupador, double preu, List<String> plataformes, int anyLlançament) {
        this.id = id;
        this.estat = estat;
        this.titol = titol;
        this.desenvolupador = desenvolupador;
        this.preu = preu;
        this.plataformes = plataformes;
        this.anyLlançament = anyLlançament;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getEstat() {
        return estat;
    }

    public void setEstat(String estat) {
        this.estat = estat;
    }

    public String getTitol() {
        return titol;
    }

    public void setTitol(String titol) {
        this.titol = titol;
    }

    public String getDesenvolupador() {
        return desenvolupador;
    }

    public void setDesenvolupador(String desenvolupador) {
        this.desenvolupador = desenvolupador;
    }

    public double getPreu() {
        return preu;
    }

    public void setPreu(double preu) {
        this.preu = preu;
    }

    public List<String> getPlataformes() {
        return plataformes;
    }

    public void setPlataformes(List<String> plataformes) {
        this.plataformes = plataformes;
    }

    public int getAnyLlançament() {
        return anyLlançament;
    }

    public void setAnyLlançament(int anyLlançament) {
        this.anyLlançament = anyLlançament;
    }

    @Override
    public String toString() {
        return "Videojoc{" +
                "id='" + id + '\'' +
                ", estat='" + estat + '\'' +
                ", titol='" + titol + '\'' +
                ", desenvolupador='" + desenvolupador + '\'' +
                ", preu=" + preu +
                ", plataformes=" + plataformes +
                ", anyLlançament=" + anyLlançament +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Videojoc)) return false;
        Videojoc videojoc = (Videojoc) o;
        return Double.compare(videojoc.preu, preu) == 0 &&
                anyLlançament == videojoc.anyLlançament &&
                Objects.equals(id, videojoc.id) &&
                Objects.equals(estat, videojoc.estat) &&
                Objects.equals(titol, videojoc.titol) &&
                Objects.equals(desenvolupador, videojoc.desenvolupador) &&
                Objects.equals(plataformes, videojoc.plataformes);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, estat, titol, desenvolupador, preu, plataformes, anyLlançament);
    }
}
