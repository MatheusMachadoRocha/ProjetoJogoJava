package objetos;

import basicas.Ferramenta;
import basicas.Objeto;
import basicas.Sala;
import ferramentas.ChaveDeFenda;
import ferramentas.Lupa;

public class Ventilacao extends Objeto {
    private int qtdeParafusos;
    private Sala salaTrancada;

    public Ventilacao(int qtdeParafusos,Sala salaTrancada){
        super("Ventilação","Uma ventilação com alguns parafusos","Você pode acessar a ventilação");
        this.qtdeParafusos = qtdeParafusos;
        this.salaTrancada = salaTrancada;
    }

    
    @Override
    public boolean usar(Ferramenta a){
        if(a instanceof ChaveDeFenda){
            ChaveDeFenda b = (ChaveDeFenda)a;
            if(b.usoChave(qtdeParafusos)){
                System.out.println("você abre todos os parafusos");
                setAcaoOk(true);
                salaTrancada.setTrancada(false);
                return true;
            }
            else{
                System.out.println("Sua chave de fenda quebrou, ela não pode mais ser usada");

                return false;
            }
        }
        if(a instanceof Lupa){
            if(salaTrancada.isTrancada()){
                System.out.println("Acho que preciso de algo para desparafusar para poder acessar");
                return true;
            } else{
                System.out.println("A ventilação está desparafusada. É possível chegar ao estoque agora.");
                return true;
            }
        }

        return false;
    }
}