package com.iphone.interfaces;

public interface ReprodutorMusical {

    void tocar();

    void pausar();
    
    /**
     * @param musica Nome da música a ser selecionada
     */
    void selecionarMusica(String musica);
}
