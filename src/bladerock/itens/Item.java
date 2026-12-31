package bladerock.itens;

public class Item {

    private int atk;
    private String nome;

    public Item(int atk, String nome) {
        this.atk = atk;
        this.nome = nome;
    }

    public int getAtk() {
        return atk;
    }

    public String getNome() {
        return nome;
    }
}
