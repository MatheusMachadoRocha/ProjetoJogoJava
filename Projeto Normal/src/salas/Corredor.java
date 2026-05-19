package salas;

import basicas.Ferramenta;
import basicas.Sala;
import basicas.Objeto;
import ferramentas.Vela;
import objetos.Ventilacao;

public class Corredor extends Sala {
    
    public Corredor(Sala salaTrancada){
        super("Corredor", false);

        Ferramenta ferr = new Vela(4);
        getFerramentas().put(ferr.getNome(), ferr);

        Objeto ventilacao = new Ventilacao(4, salaTrancada);
        getObjetos().put(ventilacao.getNome(),ventilacao);
    }
}
