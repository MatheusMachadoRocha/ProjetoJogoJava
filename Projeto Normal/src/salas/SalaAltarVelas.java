package salas;

import basicas.Engine;
import basicas.Ferramenta;
import basicas.Objeto;
import basicas.Sala;
import basicas.ObjConteiner;
import ferramentas.Vela;
import objetos.AltarVelas;
import objetos.Quadro;

public class SalaAltarVelas extends Sala {
    
    public SalaAltarVelas(Sala salaTrancada, Engine engine){
        super("Santuário", true);

        Ferramenta ferr = new Vela(2);
        getFerramentas().put(ferr.getNome(), ferr);

        Objeto obj = new AltarVelas(salaTrancada);
        getObjetos().put(obj.getNome(), obj);
        obj = new Quadro();
        getObjetos().put(obj.getNome(), obj);
        obj = new ObjConteiner("Armário", "Um armário aberto com símbolos de idolatria.", "No fundo do armário, há uma vela.", new Vela(3), engine);
        getObjetos().put(obj.getNome(), obj);
    }
}
