package com.iphone.dispositivo;


public class Main {
    
    public static void main(String[] args) {
        iPhone meuIPhone = new iPhone("iPhone 7");
        meuIPhone.exibirInfo();
        
        imprimirSeparador("TESTANDO REPRODUTOR MUSICAL");

        meuIPhone.selecionarMusica("Bohemian Rhapsody - Queen");
        meuIPhone.tocar();
        meuIPhone.pausar();
        meuIPhone.tocar();
        
        meuIPhone.selecionarMusica("Imagine - John Lennon");
        meuIPhone.tocar();
        
        imprimirSeparador("TESTANDO APARELHO TELEFÔNICO");
        
        meuIPhone.ligar("(11) 98765-4321");
        meuIPhone.encerrarChamada();
        
        meuIPhone.atender();
        meuIPhone.encerrarChamada();
        
        meuIPhone.iniciarCorreioVoz();
        
        imprimirSeparador("TESTANDO NAVEGADOR INTERNET");
        
        meuIPhone.exibirPagina("https://www.apple.com");
        meuIPhone.atualizarPagina();
        
        meuIPhone.adicionarNovaAba();
        meuIPhone.exibirPagina("https://www.github.com");
        
        meuIPhone.adicionarNovaAba();
        meuIPhone.exibirPagina("https://www.google.com");
        
        meuIPhone.fecharAba();
        
        imprimirSeparador("TESTANDO MÚLTIPLAS FUNCIONALIDADES");
        
        meuIPhone.selecionarMusica("Stairway to Heaven - Led Zeppelin");
        meuIPhone.tocar();
        
        meuIPhone.exibirPagina("https://www.spotify.com");
        
        meuIPhone.ligar("(21) 91234-5678");
        meuIPhone.pausar(); // Pausa a música durante a chamada
        meuIPhone.encerrarChamada();
        
        meuIPhone.tocar();
        
        System.out.println("\n" + "=".repeat(50));
        System.out.println("✅ Demonstração concluída com sucesso!");
        System.out.println("=".repeat(50));
    }
    
    /**
     * @param titulo Título da seção
     */
    private static void imprimirSeparador(String titulo) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("  " + titulo);
        System.out.println("=".repeat(50));
    }
}
