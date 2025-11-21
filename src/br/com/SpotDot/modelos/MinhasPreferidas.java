package br.com.SpotDot.modelos;

public class MinhasPreferidas {

    public void inclui(Audio audio) {
        if(audio.getClassificacao() >= 9) {
            System.out.println(audio.getTitulo() + " é considarado sucesso!");
        } else {
            System.out.println(audio.getTitulo() + " é boa");
        }
    }

}
