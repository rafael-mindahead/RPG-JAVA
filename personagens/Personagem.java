package personagens;
import itens.Item;
public class Personagem {
    private String Nome;
    private String Classe;
    private double Vida = 120;
    private int Nivel = 1;
    private int Moedas = 100;
    private double Ataque = 10;
    public Personagem(String nome, String classe) {
        Nome = nome;
        Classe = classe;
    }
    public String getNome() {
        return Nome;
    }
    public String getClasse() {
        return Classe;
    }
    public double getVida() {
        return Vida;
    }
    public int getNivel() {
        return Nivel;
    }
    public int getMoedas() {
        return Moedas;
    }
    public void setNome(String nome) {
        Nome = nome;
    }
    public void setClasse(String classe) {
        Classe = classe;
    }
    public void setVida(double vida) {
        Vida = vida;
    }
    public void setNivel(int nivel) {
        Nivel = nivel;
    }
    public void setMoedas(int moedas) {
        this.Moedas = moedas;
    }

    public void Atacar(Personagem inimigo){
        inimigo.Vida -= Ataque;
        Nivel ++;
        Moedas ++;
        if (inimigo.Vida < 0) {
            inimigo.Vida = 0;
        }
        System.out.println(Nome + " atacou " + inimigo.Nome);
        System.out.println("Dano: " + Ataque);
        System.out.println("Vida de " + inimigo.Nome + ": " + inimigo.Vida);
        return;
    }
    public boolean recuperouVidaNaBatalha = false;
    public void RecuperarVida(){
        if (!recuperouVidaNaBatalha) {
            double Recuperar =  Vida * 0.15;
            Vida += Recuperar;
            
            recuperouVidaNaBatalha = true;
            System.out.println("vode recuperou a sua vida");
            System.out.println("vida atual" + Vida);
        }else {
            System.out.println("voce ja recuperou vida na batalha");
        }
        return;
    }
    public void comprarItem(Item item){
        if (Moedas >= item.getPreco()) {
            Moedas -= item.getPreco();

            Vida += item.getBonusVida();
            Ataque += item.getBonusAtaque();

            System.out.println("voce comprou: " + item.getNome());
            System.out.println("moedas restantes: " + Moedas);
        } else{
            System.out.println("voce nao possui moedas suficientes");
        }
        return;
    }
    public boolean estaVivo(){
        return Vida >0;
    }
    public void ImprimirStatus(){
        System.out.println("NOME:" + Nome);
        System.out.println("CLASSE:" + Classe);
        System.out.println("VIDA:" + Vida);
        System.out.println("NIVEL" + Nivel);
        System.out.println("MOEDAS:" + Moedas);
        return;
    }   
}