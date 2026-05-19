package objetos;

import java.util.Scanner;

import basicas.*;
import ferramentas.Isqueiro;
import ferramentas.Lupa;
import ferramentas.Vela;

public class AltarVelas extends Objeto {
    private int nroVelas;
    private boolean[] sequenciaVelas;
    private Sala salaTrancada;

    public AltarVelas(Sala salaTrancada){
        super("Altar", "Um altar com cinco suportes de vela.", "Todos os cinco suportes de vela do altar estão ocupados.");
        this.nroVelas = 0;
        this.sequenciaVelas = new boolean[5];
        this.salaTrancada = salaTrancada;
    }

    @Override
    public boolean usar(Ferramenta f){
        if(f instanceof Vela){
            nroVelas++;
            System.out.println("Vela colocada no altar. Há " + nroVelas + " vela(s) colocada(s).");
            if(nroVelas == 5){
                setAcaoOk(true);
            }
            return true;
        }
        if(f instanceof Isqueiro){
            if(sequenciaCorreta()){
                System.out.println("\"Não acho que há necessidade de continuar mexendo nestas velas...\"");
            } else if(!isAcaoOk()){
                System.out.println("\"Talvez isto seja uma boa ideia mais tarde, mas não acho que vá me ajudar agora...\"");
            } else {
                String statusVela;
                Scanner input = new Scanner(System.in);
                int velaEscolhida;
    
                System.out.println("A sequência de velas se encontra na seguinte situação:");
                System.out.println("-----------------------------");
                for(int i=0; i<sequenciaVelas.length; i++){
                    statusVela = sequenciaVelas[i]? "Acesa" : "Apagada";
                    System.out.print(statusVela + " ");
                }
                System.out.println("-----------------------------");
                System.out.println("\nDeseja ascender/apagar alguma delas?");
                System.out.println("* Insira um número de 1 a 5, sendo 1 a vela mais à esquerda.");
                System.out.println("* Insira 0 se não quer fazer mudanças.");
    
                velaEscolhida = Integer.parseInt(input.nextLine());
                if(velaEscolhida >= 1 && velaEscolhida <= 5){
                    sequenciaVelas[velaEscolhida-1] = !sequenciaVelas[velaEscolhida-1];
                }
                
                if(sequenciaCorreta()){
                    salaTrancada.setTrancada(false);
                    System.out.println("As chamas das velas tornam-se verdes, e você escuta um barulho em direção ao corredor.");
                }

                return true;
            }
        }
        if(f instanceof Lupa){
            System.out.println("Os resquícios de cera derretida sugerem que este altar já foi usado muitas vezes no passado...");
            return true;
        }

        return false;
    }

    private boolean sequenciaCorreta(){
        if(sequenciaVelas[0] && !sequenciaVelas[1] && sequenciaVelas[2] && sequenciaVelas[3] && !sequenciaVelas[4]){ //10110
            return true;
        }
        return false;
    }
}
