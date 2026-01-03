package com.iphone.implementacoes;

import com.iphone.interfaces.AparelhoTelefonico;


public class AparelhoTelefonicoImpl implements AparelhoTelefonico {
    
    private boolean emChamada;
    private String numeroAtual;

    public AparelhoTelefonicoImpl() {
        this.emChamada = false;
        this.numeroAtual = null;
    }
    
    @Override
    public void ligar(String numero) {
        if (numero == null || numero.trim().isEmpty()) {
            System.out.println("❌ Número de telefone inválido.");
            return;
        }
        
        if (emChamada) {
            System.out.println("📞 Já existe uma chamada em andamento para: " + numeroAtual);
            return;
        }
        
        this.numeroAtual = numero;
        this.emChamada = true;
        System.out.println("📞 Ligando para: " + numero);
        System.out.println("🔊 Chamada em andamento...");
    }
    
    @Override
    public void atender() {
        if (emChamada) {
            System.out.println("📞 Já existe uma chamada ativa.");
        } else {
            this.emChamada = true;
            System.out.println("📱 Atendendo chamada...");
            System.out.println("🔊 Chamada conectada.");
        }
    }
    
    @Override
    public void iniciarCorreioVoz() {
        if (emChamada) {
            System.out.println("❌ Não é possível acessar o correio de voz durante uma chamada.");
            return;
        }
        
        System.out.println("📧 Iniciando correio de voz...");
        System.out.println("🎧 Você tem 3 novas mensagens.");
    }

    public void encerrarChamada() {
        if (!emChamada) {
            System.out.println("❌ Não há chamada ativa para encerrar.");
        } else {
            System.out.println("📵 Encerrando chamada com: " + (numeroAtual != null ? numeroAtual : "desconhecido"));
            this.emChamada = false;
            this.numeroAtual = null;
        }
    }
    
    /**
     * @return true se estiver em chamada, false caso contrário
     */
    public boolean isEmChamada() {
        return emChamada;
    }
    
    /**
     * @return Número de telefone atual ou null se não houver chamada
     */
    public String getNumeroAtual() {
        return numeroAtual;
    }
}
