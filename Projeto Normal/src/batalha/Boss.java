package batalha;
import java.util.Random;

public class Boss extends Personagem {
    private Random r;
    public Boss () {
        super(20);
        r = new Random();

    }
    public Integer action () {
        Integer act = r.nextInt(1);
        return act;
    }
    @Override
    public Integer getDmg() {
        Integer dmg = 0;
        dmg = r.nextInt(6);
        return dmg+1;
    }
}
