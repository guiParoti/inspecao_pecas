/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inspecao;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class Inspetor {
    
    
    public String inspetor;
    public char turno;
    public LocalDate dia = LocalDate.now();
    public boolean aprovado;
    
    


    public Inspetor(String nome, char turno){
        
        this.inspetor = nome;
        this.turno = turno;
        
    }
    
    public void registrarProd(Saco saco){
        
        DateTimeFormatter producao = DateTimeFormatter.ofPattern("dd/MM/yy");
        String diaF = dia.format(producao);
        
        System.out.println("Producao: " + diaF + "\nInspetor: " + this.getInspetor());
        System.out.println("Turno: " + this.getTurno());
        System.out.println("---------------------------");
        System.out.println(this.getInspetor() + " pegou pra inspecionar " + saco.descricao);

    
    }
    
    public void inspecionar(Saco saco){
        
        Random aleatorio = new Random();
       
        int[] problemas = new int[3];
        int[] revisao = new int[2];
        problemas[0] = 0;
        problemas[1] = 1;
        problemas[2] = 2;
        
        revisao[0] = 0;
        revisao[1] = 1;
        
        int indiceP = aleatorio.nextInt(problemas.length);
        
        switch(indiceP){
           
            case 0:
                System.out.println("\n" + 0 + " problemas encontrados!");
                this.aprovado = true;
                break;
            case 1:
                System.out.println("\n" + 1 + " problemas encontrados!");
                System.out.println("Revisando...\nRevisando...");
                indiceP = aleatorio.nextInt(revisao.length);
                System.out.println(indiceP + " problemas encontrados!");
                
                if(indiceP == 0){
                    this.aprovado = true;
                }else{
                    this.aprovado = false;
                }
                break;
                
            default:
                System.out.println("\n" + 3 + " problemas encontrados!");
                this.aprovado = false;
                break;  
        }
         System.out.println("---------------------------");
        
    }
    
    
    public void aprovar(){
        
        DateTimeFormatter producaoMes = DateTimeFormatter.ofPattern("MM");
        DateTimeFormatter producaoDA = DateTimeFormatter.ofPattern("dd/MM/yy");
        String mesF = dia.format(producaoMes);
        String diaF = dia.format(producaoDA);
        
        if(this.aprovado){
            System.out.println("       APROVADO\n" + "          " + mesF + "          " + "\n       " + this.inspetor + "\n       " + diaF);
        }
        if(this.aprovado != true){
            System.out.println("       REPROVADO\n" + "          " + mesF + "          " + "\n       " + this.inspetor + "\n       " + diaF);
        }
        System.out.println("---------------------------\n");
        
    }
    
    //public void desenhar(){
        
        //System.out.println(" __ __ __ __ __ __ __ __ __");
        //for(int c = 0; c < 5; c++){
            //System.out.println("|");
        //}
        //System.out.println(" __ __ __ __ __ __ __ __ __");
    //}

    public String getInspetor() {
        return inspetor;
    }

    public void setInspetor(String inspetor) {
        this.inspetor = inspetor;
    }

    public char getTurno() {
        return turno;
    }

    public void setTurno(char turno) {
        this.turno = turno;
    }
    
    
}
