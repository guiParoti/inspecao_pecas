/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package inspecao;

/**
 *
 * @author Pichau
 */
public class Inspecao {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        
        Inspetor inspetor = new Inspetor("Guilherme", 'A');
        Saco saco = new Saco();
        saco.OrdemMontagem("103");
        inspetor.registrarProd(saco);
        inspetor.inspecionar(saco);
        inspetor.aprovar();
        
        Inspetor inspetor2 = new Inspetor("Silvana", 'A');
        Saco saco2 = new Saco();
        saco2.OrdemMontagem("105");
        inspetor2.registrarProd(saco2);
        inspetor2.inspecionar(saco2);
        inspetor2.aprovar();
        
        Inspetor inspetor3 = new Inspetor("Janaina", 'B');
        Saco saco3 = new Saco();
        saco3.OrdemMontagem("101");
        inspetor3.registrarProd(saco3);
        inspetor3.inspecionar(saco3);
        inspetor3.aprovar();
        
        Inspetor inspetor4 = new Inspetor("Anya", 'B');
        Saco saco4 = new Saco();
        saco4.OrdemMontagem("101");
        inspetor4.registrarProd(saco4);
        inspetor4.inspecionar(saco4);
        inspetor4.aprovar();
        
        
        
        
        
        
        
        
        
        
    }
    
}
