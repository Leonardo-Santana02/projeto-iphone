package com.iphone.implementacoes;

import com.iphone.interfaces.NavegadorInternet;
import java.util.ArrayList;
import java.util.List;

public class NavegadorInternetImpl implements NavegadorInternet {
    
    private String paginaAtual;
    private List<String> abas;
    private int abaAtiva;

    public NavegadorInternetImpl() {
        this.abas = new ArrayList<>();
        this.abas.add("about:blank");
        this.abaAtiva = 0;
        this.paginaAtual = "about:blank";
    }
    
    @Override
    public void exibirPagina(String url) {
        if (url == null || url.trim().isEmpty()) {
            System.out.println("❌ URL inválida.");
            return;
        }
        
        this.paginaAtual = url;
        this.abas.set(abaAtiva, url);
        System.out.println("🌐 Exibindo página: " + url);
        System.out.println("✅ Página carregada com sucesso.");
    }
    
    @Override
    public void adicionarNovaAba() {
        abas.add("about:blank");
        abaAtiva = abas.size() - 1;
        paginaAtual = "about:blank";
        System.out.println("➕ Nova aba adicionada.");
        System.out.println("📑 Total de abas abertas: " + abas.size());
    }
    
    @Override
    public void atualizarPagina() {
        if (paginaAtual == null || paginaAtual.equals("about:blank")) {
            System.out.println("🔄 Nenhuma página para atualizar.");
            return;
        }
        
        System.out.println("🔄 Atualizando página: " + paginaAtual);
        System.out.println("✅ Página atualizada com sucesso.");
    }
    
    /**
     * @return URL da página atual
     */
    public String getPaginaAtual() {
        return paginaAtual;
    }
    
    /**
     * @return Lista de URLs das abas
     */
    public List<String> getAbas() {
        return new ArrayList<>(abas);
    }
    
    /**
     * @return Índice da aba ativa
     */
    public int getAbaAtiva() {
        return abaAtiva;
    }

    public void fecharAba() {
        if (abas.size() == 1) {
            System.out.println("❌ Não é possível fechar a última aba.");
            return;
        }
        
        abas.remove(abaAtiva);
        if (abaAtiva >= abas.size()) {
            abaAtiva = abas.size() - 1;
        }
        paginaAtual = abas.get(abaAtiva);
        System.out.println("❌ Aba fechada. Total de abas: " + abas.size());
    }
}
