/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucb.estudo.poo;

/**
 *
 * @author raiane.souza
 */
public class BateriaExercicio extends InstrumentosMusicais {
    private int numeroPecas;
    
    public BateriaExercicio(String nome, String material, int numeroPecas){
        super(nome, material);
        this.numeroPecas = numeroPecas;
    }
    
    @Override
    public void tocar(){
        System.out.println("Marcando o ritmo na " + nome + " com " + this.getNumeroPecas() + " peças.");
        System.out.println("Boom! Tss! Bomm! Tss! ");
    }
    
    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando a tensão das peles dos tambores.");
    }
    
    @Override
    public void mostrarInformacoes(){
        super.mostrarInformacoes();
        System.out.println("Número de peças: " + numeroPecas);
    }
    
    public int getNumeroPecas() {
        return numeroPecas;
    }
}
