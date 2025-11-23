package br.com.fiap.NextStep.model;


public class Habilidade {

    private int idHabilidade;
    private String nmHabilidade;
    private String dsCategoria;
    private String dsDescricao;


    public int getIdHabilidade() {
        return idHabilidade;
    }
    public void setIdHabilidade(int idHabilidade) {
        this.idHabilidade = idHabilidade;
    }
    public String getNmHabilidade() {
        return nmHabilidade;
    }
    public void setNmHabilidade(String nmHabilidade) {
        this.nmHabilidade = nmHabilidade;
    }
    public String getDsCategoria() {
        return dsCategoria;
    }
    public void setDsCategoria(String dsCategoria) {
        this.dsCategoria = dsCategoria;
    }
    public String getDsDescricao() {
        return dsDescricao;
    }
    public void setDsDescricao(String dsDescricao) {
        this.dsDescricao = dsDescricao;
    }
}