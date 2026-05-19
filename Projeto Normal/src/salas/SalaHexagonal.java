package salas;

import basicas.Engine;
import basicas.Objeto;
import basicas.Sala;
import objetos.Detonador;
import objetos.ParedeSuspeita;

public class SalaHexagonal extends Sala {
    
    public SalaHexagonal(Engine engine){
        super("Hall_de_entrada", true);

        ParedeSuspeita parede = new ParedeSuspeita(engine);
        getObjetos().put(parede.getNome(), parede);
        Objeto obj = new Detonador(engine, parede);
        getObjetos().put(obj.getNome(), obj);
    }
}
