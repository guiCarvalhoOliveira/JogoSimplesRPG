package Personagens;

import MetodoEspecial.Curar;

public class Mago extends Personagem implements Curar {

    public Mago(String nome, int vidaAtual, int vidaMaxima, int forca, String habilidadeEspecial) {
        super(nome, vidaAtual, vidaMaxima, forca, habilidadeEspecial);
    }

    static final int DANO_MAGICO_EXTRA = 20;

    @Override
    public void atacar(Personagem alvo){
        System.out.println(getNome() + " atacou " + alvo.getNome()+ "(" + alvo.getVidaAtual() + ")");
        alvo.receberDano(getForca() + DANO_MAGICO_EXTRA);
        System.out.print("Alvo: \n" + alvo.getNome() + "Vida: " + alvo.getVidaAtual());
    }
    
    

    @Override
    public void curar(){
        if(getVidaAtual() < getVidaMaxima()){
            setVidaAtual(getVidaAtual() + getForca());
            System.out.println(getNome() + " usou '" + getHabilidadeEspecial());
            if(getVidaAtual() > getVidaMaxima()){
                setVidaAtual(getVidaMaxima());
                
            }
            System.out.println("Vida: " + getVidaAtual());
    }else{
        System.out.print("Sua vida já está cheia");
    }
}}
