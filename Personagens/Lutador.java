package Personagens;

import MetodoEspecial.AumentarVida;

public class Lutador extends Personagem implements AumentarVida{

    public Lutador(String nome, int vidaAtual, int vidaMaxima, int forca, String habilidadeEspecial) {
        super(nome, vidaAtual, vidaMaxima, forca, habilidadeEspecial);
    }

    @Override
    public void atacar(Personagem alvo){
        //VIDA do ALVO vai reduzir conforme a FORÇA do LUTADOR
        System.out.println(getNome() + " atacou " + alvo.getNome() + "(" + alvo.getVidaAtual() + ")");
         alvo.receberDano(getForca());
         System.out.println("Dano causado: " + getForca() + "\nVida do alvo: " + getVidaAtual());
    }

    

    @Override
    public void aumentarVidaMaxima(){
        System.out.println(getNome() + " usou '" + getHabilidadeEspecial() + "'");
        int dvm = getVidaMaxima() * 2;
        setVidaMaxima(dvm);
        setVidaAtual(getVidaAtual()*2);
        System.out.println("Vida Atual: " + getVidaAtual() + "\nVida Máxima: " + getVidaMaxima());
    }
    

}
