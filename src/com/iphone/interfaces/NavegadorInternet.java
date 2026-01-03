package com.iphone.interfaces;

public interface NavegadorInternet {
    
    /**
     * @param url Endereço da página web a ser exibida
     */
    void exibirPagina(String url);

    void adicionarNovaAba();

    void atualizarPagina();
}
