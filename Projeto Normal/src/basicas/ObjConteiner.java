package basicas;

import ferramentas.Lupa;

public class ObjConteiner extends Objeto{
    private Engine engine;
    private String textoAchouFerramenta;
    private Ferramenta ferramentaEscondida;

    public ObjConteiner(String nome, String descricao, String textoAchouFerramenta, Ferramenta f, Engine engine){
        super(nome, descricao, descricao);
        this.engine = engine;
        this.textoAchouFerramenta = textoAchouFerramenta;
        this.ferramentaEscondida = f;
    }

    public boolean usar(Ferramenta f){
        if(isAcaoOk()){
            System.out.println("Não parece haver mais nada escondido aqui.");
            return false;
        }
        if(f instanceof Lupa){
            System.out.println(textoAchouFerramenta);
            this.engine.getMochila().guardarFerramenta(ferramentaEscondida);
            System.out.println("Ferramenta " + ferramentaEscondida.getNome() + " guardada!");
            setAcaoOk(true);
            return true;
        }

        return false;
    }   
}
