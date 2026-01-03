package com.iphone.implementacoes;

import com.iphone.interfaces.ReprodutorMusical;


public class ReprodutorMusicalImpl implements ReprodutorMusical {
    
    private String musicaAtual;
    private boolean tocando;

    public ReprodutorMusicalImpl() {
        this.musicaAtual = null;
        this.tocando = false;
    }
    
    @Override
    public void tocar() {
        if (musicaAtual == null) {
            System.out.println("🎵 Nenhuma música selecionada. Selecione uma música primeiro.");
            return;
        }
        
        if (tocando) {
            System.out.println("🎵 A música já está tocando.");
        } else {
            tocando = true;
            System.out.println("▶️  Reproduzindo: " + musicaAtual);
        }
    }
    
    @Override
    public void pausar() {
        if (!tocando) {
            System.out.println("⏸️  A reprodução já está pausada.");
        } else {
            tocando = false;
            System.out.println("⏸️  Música pausada: " + musicaAtual);
        }
    }
    
    @Override
    public void selecionarMusica(String musica) {
        if (musica == null || musica.trim().isEmpty()) {
            System.out.println("❌ Nome de música inválido.");
            return;
        }
        
        this.musicaAtual = musica;
        this.tocando = false;
        System.out.println("🎵 Música selecionada: " + musica);
    }
    
    /**
     * @return Nome da música atual ou null se nenhuma estiver selecionada
     */
    public String getMusicaAtual() {
        return musicaAtual;
    }
    
    /**
     * @return true se estiver tocando, false caso contrário
     */
    public boolean isTocando() {
        return tocando;
    }
}
