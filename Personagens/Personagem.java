package Personagens;
public abstract class Personagem {
    private String nome;
    private int vidaAtual;
    private int vidaMaxima;
    private int forca;
    private String habilidadeEspecial;
    public Personagem(String nome, int vidaAtual, int vidaMaxima, int forca, String habilidadeEspecial) {
        if (vidaMaxima<=0) throw new IllegalArgumentException("Vida não pode ser menor ou igual a 0");
        if (forca<=0) throw new IllegalArgumentException("Força inválida");
        
        this.nome = nome;
        this.vidaAtual = vidaAtual;
        this.vidaMaxima = vidaMaxima;
        this.forca = forca;
        this.habilidadeEspecial = habilidadeEspecial;
    }
    
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public int getVidaAtual() {
        return vidaAtual;
    }
    public void setVidaAtual(int vidaAtual) {
        this.vidaAtual = vidaAtual;
    }
    public int getVidaMaxima(){
        return vidaMaxima;
    }
    public void setVidaMaxima(int vidaMaxima){
        this.vidaMaxima = vidaMaxima;
    }
    public int getForca() {
        return forca;
    }
    public void setForca(int forca) {
        this.forca = forca;
    }
    public String getHabilidadeEspecial() {
        return habilidadeEspecial;
    }
    public void setHabilidadeEspecial(String habilidadeEspecial) {
        this.habilidadeEspecial = habilidadeEspecial;
    }

    public abstract void atacar(Personagem alvo);
    
    
    protected void morrer(){
       System.out.println(getNome()+ " morreu!");     
    }

   public void receberDano(int dano){
    setVidaAtual(getVidaAtual() - dano);
    if(getVidaAtual() <= 0){
        setVidaAtual(0);
        morrer();
    }
}

    

}
