package Personagens;

import MetodoEspecial.Potenciador;

public class Atirador extends Personagem implements Potenciador {

    public Atirador(String nome, int vidaAtual, int vidaMaxima, int forca, String habilidadeEspecial) {
        super(nome, vidaAtual, vidaMaxima, forca, habilidadeEspecial);
    }

    

    
    @Override
    public void atacar(Personagem alvo){
        System.out.println(getNome() + " atacou " + alvo.getNome()+ "(" + alvo.getVidaAtual() + ")");
        
        alvo.receberDano(getForca() * 2);
        System.out.println("Alvo: " + alvo.getNome() + "\nVida do Alvo: " + alvo.getVidaAtual() );
    }

    @Override 
    public void aumentarDano(){
        System.out.println(getNome() + " usou " + getHabilidadeEspecial());
        setForca(getForca()*2);
        System.out.println("Força: " + getForca());
    }
    

}
