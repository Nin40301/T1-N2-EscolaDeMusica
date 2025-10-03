/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ucb.estudo.poo;

/**
 *
 * @author raiane.souza
 */
public class SaxofoneExercicio extends InstrumentosMusicais {
    private String tipo;
    
    public SaxofoneExercicio(String nome, String material, String tipo){
        super(nome, material);
        this.tipo = tipo;
    }
    
    @Override
    public void tocar(){
        System.out.println("Tocando jass suave no " + super.getNome() + " " + tipo + "...");
        System.out.println("Melodia envolvente de saxofone ");
    }
    
    @Override
    public void afinar() {
        super.afinar();
        System.out.println("Ajustando a embocadura e as chaves do saxofone.");
    }
    
    @Override
    public void mostrarInformacoes() {
        super.mostrarInformacoes();
        System.out.println("Tipo: " + tipo);
    }
    
    public String getTipo(){
        return tipo;
    }
    
}
