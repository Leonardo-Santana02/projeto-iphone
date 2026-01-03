package com.iphone.dispositivo;

import com.iphone.interfaces.ReprodutorMusical;
import com.iphone.interfaces.AparelhoTelefonico;
import com.iphone.interfaces.NavegadorInternet;
import com.iphone.implementacoes.ReprodutorMusicalImpl;
import com.iphone.implementacoes.AparelhoTelefonicoImpl;
import com.iphone.implementacoes.NavegadorInternetImpl;

public class iPhone implements ReprodutorMusical, AparelhoTelefonico, NavegadorInternet {
    
    private final ReprodutorMusicalImpl reprodutorMusical;
    private final AparelhoTelefonicoImpl aparelhoTelefonico;
    private final NavegadorInternetImpl navegadorInternet;
    private final String modelo;

    /**
     *
     * @param modelo Modelo do iPhone (ex: "iPhone 7")
     */

    public iPhone(String modelo) {
        this.modelo = modelo;
        this.reprodutorMusical = new ReprodutorMusicalImpl();
        this.aparelhoTelefonico = new AparelhoTelefonicoImpl();
        this.navegadorInternet = new NavegadorInternetImpl();
        
        System.out.println("📱 " + modelo + " inicializado com sucesso!");
        System.out.println("✨ Todas as funcionalidades estão prontas para uso.\n");
    }

    public iPhone() {
        this("iPhone 7");
    }

    @Override
    public void tocar() {
        System.out.println("\n[REPRODUTOR MUSICAL]");
        reprodutorMusical.tocar();
    }
    
    @Override
    public void pausar() {
        System.out.println("\n[REPRODUTOR MUSICAL]");
        reprodutorMusical.pausar();
    }
    
    @Override
    public void selecionarMusica(String musica) {
        System.out.println("\n[REPRODUTOR MUSICAL]");
        reprodutorMusical.selecionarMusica(musica);
    }

    @Override
    public void ligar(String numero) {
        System.out.println("\n[APARELHO TELEFÔNICO]");
        aparelhoTelefonico.ligar(numero);
    }
    
    @Override
    public void atender() {
        System.out.println("\n[APARELHO TELEFÔNICO]");
        aparelhoTelefonico.atender();
    }
    
    @Override
    public void iniciarCorreioVoz() {
        System.out.println("\n[APARELHO TELEFÔNICO]");
        aparelhoTelefonico.iniciarCorreioVoz();
    }

    @Override
    public void exibirPagina(String url) {
        System.out.println("\n[NAVEGADOR INTERNET]");
        navegadorInternet.exibirPagina(url);
    }
    
    @Override
    public void adicionarNovaAba() {
        System.out.println("\n[NAVEGADOR INTERNET]");
        navegadorInternet.adicionarNovaAba();
    }
    
    @Override
    public void atualizarPagina() {
        System.out.println("\n[NAVEGADOR INTERNET]");
        navegadorInternet.atualizarPagina();
    }

    /**
     * @return Modelo do dispositivo
     */
    public String getModelo() {
        return modelo;
    }
    
    /**
     * Exibe informações sobre o dispositivo.
     */
    public void exibirInfo() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("📱 Informações do Dispositivo");
        System.out.println("=".repeat(50));
        System.out.println("Modelo: " + modelo);
        System.out.println("Funcionalidades:");
        System.out.println("  ✓ Reprodutor Musical");
        System.out.println("  ✓ Aparelho Telefônico");
        System.out.println("  ✓ Navegador Internet");
        System.out.println("=".repeat(50) + "\n");
    }
    
    /**
     */
    public void encerrarChamada() {
        System.out.println("\n[APARELHO TELEFÔNICO]");
        aparelhoTelefonico.encerrarChamada();
    }
    
    /**
     */
    public void fecharAba() {
        System.out.println("\n[NAVEGADOR INTERNET]");
        navegadorInternet.fecharAba();
    }
}
