package br.com.fiap.NextStep.model;


public class Curso {

    private int idCurso;
    private String nmCurso;
    private String dsPlataforma;
    private String dsLink;
    private double vlCurso;
    private int qtHoras;


    public int getIdCurso() {
        return idCurso;
    }
    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }
    public String getNmCurso() {
        return nmCurso;
    }
    public void setNmCurso(String nmCurso) {
        this.nmCurso = nmCurso;
    }
    public String getDsPlataforma() {
        return dsPlataforma;
    }
    public void setDsPlataforma(String dsPlataforma) {
        this.dsPlataforma = dsPlataforma;
    }
    public String getDsLink() {
        return dsLink;
    }
    public void setDsLink(String dsLink) {
        this.dsLink = dsLink;
    }
    public double getVlCurso() {
        return vlCurso;
    }
    public void setVlCurso(double vlCurso) {
        this.vlCurso = vlCurso;
    }
    public int getQtHoras() {
        return qtHoras;
    }
    public void setQtHoras(int qtHoras) {
        this.qtHoras = qtHoras;
    }
}