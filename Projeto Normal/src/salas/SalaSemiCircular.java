package salas;

import basicas.Engine;
import basicas.Ferramenta;
import basicas.ObjConteiner;
import basicas.Objeto;
import basicas.Sala;
import ferramentas.Dinamite;
import ferramentas.Isqueiro;
import ferramentas.Vela;
import ferramentas.ChaveDeFenda;
import objetos.Alavanca;
import objetos.Lustre;

public class SalaSemiCircular extends Sala{
    
    public SalaSemiCircular(Engine engine){
        super("Sala_de_reuniões", false);

        Ferramenta ferr = new Isqueiro();
        getFerramentas().put(ferr.getNome(), ferr);
        ferr = new Dinamite();
        getFerramentas().put(ferr.getNome(), ferr);

        Objeto obj = new ObjConteiner("Candelabro", "Um candelabro de prata, sem chamas acesas.", "Há uma única vela no candelabro...", new Vela(5), engine);
        getObjetos().put(obj.getNome(), obj);

        Alavanca alavanca = new Alavanca();
        getObjetos().put(alavanca.getNome(),alavanca);

        Objeto objCondi = new Lustre(new ChaveDeFenda(4),engine, alavanca);
        getObjetos().put(objCondi.getNome(), objCondi);
    }
}
