package objetos;

import basicas.Engine;
import basicas.Ferramenta;
import basicas.Objeto;
import ferramentas.Lupa;

public class Lustre extends Objeto{
    private Engine engine;
    private Ferramenta ferramentaEscondida;
    private Alavanca al;

    public Lustre(Ferramenta f, Engine engine, Alavanca al){
        super("Lustre", "Um lustre, parece ter algo escondido nele.", "Um lustre, parece ter algo escondido nele.");
        this.engine = engine;
        this.ferramentaEscondida = f;
        this.al = al;
    }

    public boolean usar(Ferramenta f){
        if(isAcaoOk()){
            System.out.println("Não parece haver mais nada escondido aqui.");
            return false;
        }
        if(f instanceof Lupa && this.al.getAlavancaOn() == true){
            System.out.println("Há uma chave de fenda desgasta nele, você acha melhor usar ela com sabedoria");
            this.engine.getMochila().guardarFerramenta(ferramentaEscondida);
            System.out.println("Ferramenta " + ferramentaEscondida.getNome() + " guardada!");
            setAcaoOk(true);
            return true;
        }
        if(f instanceof Lupa && this.al.getAlavancaOn() == false){
            System.out.println("O lustre está fora do alcance...");
            return true;
        }

        return false;
    }   
}
