package batalha;
import java.util.Random;

public class PersonagemPrincipal extends Personagem {
    private Random r;
    private boolean faca;

    public PersonagemPrincipal (boolean faca) {
        super (20);
        r = new Random();
        this.faca = faca;
    }

    @Override
    public Integer getDmg () {
        Integer dmg = 0;
        if (faca) {
            dmg += 4;
        }
        dmg += r.nextInt(5);
        return dmg+1;
    }
}