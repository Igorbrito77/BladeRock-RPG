package bladerock.personagens;

public class Enemy extends Character {

    private TipoInimigo tipo;

    public Enemy(int life, int attack, String nome, TipoInimigo tipo) {
        super(life, attack);
        this.setNome(nome);
        this.tipo = tipo;
    }

    public TipoInimigo getTipo() {
        return tipo;
    }

}
