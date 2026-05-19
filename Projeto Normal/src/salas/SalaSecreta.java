package salas;

import basicas.Sala;
import ferramentas.Faca;
import basicas.Engine;
import basicas.Ferramenta;
import basicas.Objeto;
import basicas.Sala;

public class SalaSecreta extends Sala{
    
    public SalaSecreta(){
        super("Estoque", true);

        Ferramenta ferr = new Faca();
        getFerramentas().put(ferr.getNome(), ferr);
    }
}
