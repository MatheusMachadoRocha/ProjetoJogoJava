package objetos;

import basicas.Ferramenta;
import basicas.Objeto;
import ferramentas.Lupa;

public class Pagina extends Objeto{

    public Pagina(){
        super("Página", "Uma página jogada no chão, cheia de rabiscos.", "Uma página jogada no chão, cheia de rabiscos." );
    }

    @Override
    public boolean usar(Ferramenta f){
        if(f instanceof Lupa){
            System.out.println("Analisando os rabiscos mais de perto, percebe-se:");
            System.out.println("8 cabras;");
            System.out.println("7 abelhas.");
            return true;
        }

        return false;
    }
}
