package objetos;

import basicas.Ferramenta;
import basicas.Objeto;
import ferramentas.Lupa;

public class Escrivaninha extends Objeto {
    
    public Escrivaninha(){
        super("Escrivaninha", "Uma pequena escrivaninha antiga de madeira.", "Uma pequena escrivaninha antiga de madeira.");
    }

    @Override
    public boolean usar(Ferramenta f){
        if(f instanceof Lupa){
            System.out.println("Você percebe uma gaveta na escrivaninha. Abrindo-a, você uma página parcialmente rasgada, repleta de rabiscos.");
            System.out.println("Analisando os rabiscos mais de perto, percebe-se:");
            System.out.println("3 bois;");
            System.out.println("5 dinossauros.");
            return true;
        }

        return false;
    }
}
