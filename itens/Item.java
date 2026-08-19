package itens;
public class Item {

    private String nome;
    private int preco;
    private double bonusVida;
    private double bonusAtaque;

    public Item(String nome, int preco, double bonusVida, double bonusAtaque) {
        this.nome = nome;
        this.preco = preco;
        this.bonusVida = bonusVida;
        this.bonusAtaque = bonusAtaque;
    }

    public String getNome() {
        return nome;
    }

    public int getPreco() {
        return preco;
    }

    public double getBonusVida() {
        return bonusVida;
    }

    public double getBonusAtaque() {
        return bonusAtaque;
    }
}