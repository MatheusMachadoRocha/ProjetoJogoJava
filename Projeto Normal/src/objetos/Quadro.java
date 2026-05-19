package objetos;

import basicas.Ferramenta;
import basicas.Objeto;
import ferramentas.Lupa;

public class Quadro extends Objeto{

    public Quadro(){
        super("Quadro", "Um quadro portando a imagem de um homem bem-vestido.", "Um quadro portando a imagem de um homem bem-vestido.");
    }

    @Override
    public boolean usar(Ferramenta f){
        if(f instanceof Lupa){
            System.out.println("Você percebe que, atrás do quadro, está desenhado com tinta carmim uma vela, ao lado do número \"22\".");
            return true;
        }

        return false;
    }
    
}
