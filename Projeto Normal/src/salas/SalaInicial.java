package salas;

import basicas.Engine;
import basicas.Ferramenta;
import basicas.ObjConteiner;
import basicas.Objeto;
import basicas.Sala;
import ferramentas.Lupa;
import ferramentas.Vela;
import objetos.Escrivaninha;
import objetos.Padlock;
import objetos.Pagina;

public class SalaInicial extends Sala{
    
    public SalaInicial(Sala salaTrancada, Engine engine){
        super("Escritório", false);

        Ferramenta ferr = new Lupa();
        getFerramentas().put(ferr.getNome(), ferr);

        Objeto obj = new Padlock(salaTrancada);
        getObjetos().put(obj.getNome(), obj);
        obj = new Pagina();
        getObjetos().put(obj.getNome(), obj);
        obj = new Escrivaninha();
        getObjetos().put(obj.getNome(), obj);
        obj = new ObjConteiner("Estante", "Uma estante antiga e alta de madeira.", "Na última prateleira, você acha uma vela.", new Vela(1), engine);
        getObjetos().put(obj.getNome(), obj);
    }
}
