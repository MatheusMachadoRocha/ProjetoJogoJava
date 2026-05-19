package objetos;

import basicas.Ferramenta;
import basicas.Objeto;
import ferramentas.Lupa;

public class Alavanca extends Objeto {
    private boolean alavancaOn;

    public Alavanca(){
        super("Alavanca","Uma alavanca virada para baixo onde em baixo está escrito off seria bom você olhar mais de perto antes de mexer nela","Acho que não preciso mexecer nessa alavanca novamente");
        this.alavancaOn = false;
    }

    public boolean getAlavancaOn(){
        return alavancaOn;
    }
    

    @Override
    public boolean usar(Ferramenta f){
        if(f instanceof Lupa){
            System.out.println("Você percebe que se virar a alavanca para cima ela ligará algo");
            System.out.println("Você liga a alavanca e percebe o lustre baixando");
            this.alavancaOn = true;
            return true;
        }

        return false;
    }
}