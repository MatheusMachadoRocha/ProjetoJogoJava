package batalha;
import java.util.Random;

public abstract class Personagem {
    private Integer vida;
    private boolean shield;
    private Random r;

    public Personagem (Integer vida) {
        this.vida = vida;
        this.shield = false;
        r = new Random();
    }

    public Integer getVida () {
        return vida;
    }

    public abstract Integer getDmg ();

    public void getShield() {
        shield = true;
    }

    public boolean hasShield () {
        return this.shield == true;
    }

    public void receiveDmg (Integer dmg) {
        if (hasShield()) {
            this.shield = false;
            return;
        }
        if (vida-dmg < 0) {
            vida = 0;
        } else {
            vida -= dmg;
        }
    }
}
