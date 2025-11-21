package br.com.SpotDot.modelos;

public class Audio {

    private String titulo;
    private int totalReproducao;
    private int curtidas;
    private int classificacao;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getTotalReproducao() {
        return totalReproducao;
    }

    public int getCurtidas() {
        return curtidas;
    }

    public int getClassificacao() {
        return classificacao;
    }

    public void curtir () {
        this.curtidas++;
    }

    public void reproduz() {
        this.totalReproducao++;
    }
}
