/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inspecao;

import java.util.ArrayList;
import java.util.Random;

/**
 *
 * @author Pichau
 */
public class Saco {
    
    public String descricao;
    public String barracao;
    public int cod;
    public double peso;
    Random escolher = new Random();
    public ArrayList<Integer> lotes = new ArrayList();
    public String[] tipos = new String[7];
    public String tipoEscolhido;
    public int lote;
    public boolean aprovado;
    
    
    public void gerarLote(){
         
        for(int l = 300; l < 450; l++){
            lotes.add(l);
        }
        
        int indiceL = escolher.nextInt(this.lotes.size());
        this.setLote(this.lotes.get(indiceL));
        
    }
    
    
    public void OrdemMontagem(String barracao){
        this.barracao = barracao;
        gerarLote();
        gerarDescricao();
       
        switch(descricao){
            
            case "MODULO DA TOMADA 2P+T MODULAR 20A":
                this.tipoEscolhido = tipos[0];
                this.cod = 590000010;
                this.peso = 9.000;
                break;
            case "TOMADA 2P+T 10A IDEALE BRANCA":
                this.tipoEscolhido = tipos[6];
                this.cod = 52006000;
                this.peso = 10.00;
                break;
            case "TOMADA 2P+T 10A SOBREPLUS CX":
                this.tipoEscolhido = tipos[3];
                this.cod = 57000000;
                this.peso = 10.00;
                break;
            case "BENJAMIN 2P+T 10A BRANCO":
                this.tipoEscolhido = tipos[5];
                this.cod = 58450100;
                this.peso = 12.00;
                break;
            case "MODULO SIMPLES IDEALE BRANCO":
                this.tipoEscolhido = tipos[1];
                this.cod = 52005000;
                this.peso = 7.000;
                break;
            case "MODULO SIMPLES MODULAR BRANCO":
                this.tipoEscolhido = tipos[1];
                this.cod = 59000000;
                this.peso = 8.000;
                break;
            case "EXTENSAO 2P+T 10M BRANCA CABO PP":
                this.tipoEscolhido = tipos[6];
                this.cod = 58680000;
                this.peso = 15.00; 
                break;
        }
        System.out.print("---------------------------");
        System.out.println("\nOrdem de Montagem\nLote: " + tipoEscolhido + barracao + "/" + lote);
        System.out.println("Descricao: " + this.descricao + "\nCod: " + this.cod + "\nPeso: " + this.peso + "\n");
        System.out.println("---------------------------");
    }
    
    public void gerarDescricao(){
        
        tipos[0] = "TM ";
        tipos[1] = "MO ";
        tipos[2] = "ME ";
        tipos[3] = "MC ";
        tipos[4] = "SO ";
        tipos[5] = "PI ";
        tipos[6] = "T ";
        
        //int indiceT = escolher.nextInt(tipos.length); 
        //this.tipoEscolhido = tipos[indiceT];
        
        String[] descrisoes = new String[7];
        
        descrisoes[0] = "MODULO DA TOMADA 2P+T MODULAR 20A";
        descrisoes[1] = "TOMADA 2P+T 10A IDEALE BRANCA";
        descrisoes[2] = "TOMADA 2P+T 10A SOBREPLUS CX";
        descrisoes[3] = "BENJAMIN 2P+T 10A BRANCO";
        descrisoes[4] = "MODULO SIMPLES IDEALE BRANCO";
        descrisoes[5] = "MODULO SIMPLES MODULAR BRANCO";
        descrisoes[6] = "EXTENSAO 2P+T 10M BRANCA CABO PP";
        
        
        int indiceD  = escolher.nextInt(descrisoes.length);
        this.descricao = descrisoes[indiceD];
        
    }

    public int getLote() {
        return lote;
    }

    public void setLote(int lote) {
        this.lote = lote;
    }

    public String getTipoEscolhido() {
        return tipoEscolhido;
    }

    public void setTipoEscolhido(String tipo) {
        this.tipoEscolhido = tipo;
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
    