package objetos;

import java.util.Scanner;

import basicas.Engine;
import basicas.Ferramenta;
import basicas.Objeto;
import ferramentas.Dinamite;
import ferramentas.Lupa;

public class Detonador extends Objeto{
    private boolean dinamiteColocado;
    private Engine engine;
    private ParedeSuspeita parede;

    public Detonador(Engine engine, ParedeSuspeita parede){
        super("Detonador", "Um detonador de dinamite, próximo à uma parede rachada.", "Nada resta além de escombros...");
        this.dinamiteColocado = false;
        this.engine = engine;
        this.parede = parede;
    }
    
    @Override
    public boolean usar(Ferramenta f){
        if(f instanceof Dinamite){
            dinamiteColocado = true;
            System.out.println("Você liga o dinamite na ponta do fio do detonador. Prossiga com muito cuidado...");
            return true;
        }
        if(f instanceof Lupa){
            if(!dinamiteColocado){
                System.out.println("Notam-se instruções de uso na caixa detonadora.");
                System.out.println("Mais relevantemente, percebe-se que não há dinamite ligado ao fio do detonador.");
                return true;
            }
            if(isAcaoOk()){
                System.out.println("\"A explosão foi violenta, ainda bem que operei o detonador corretamente...\"");
                return true;
            }

            Scanner input = new Scanner(System.in);
            String aux;
            long momentoInicial;
            long momentoFinal;
            double duracao;

            System.out.println("Com o dinamite já colocado, você lê as instruções da caixa detonadora:");
            System.out.println("    -> APÓS LEVANTAR O PISTÃO, AGUARDE 5 SEGUNDOS E ENTÃO O EMPURRE PARA BAIXO.");
            System.out.println("    -> SEGURAR POR MUITO TEMPO, OU EMPURRAR MUITO CEDO, PODERÁ CAUSAR ACIDENTES LETAIS!!!");
            System.out.println("Deseja tentar utilizar o detonador? (Digite S ou N)");
            aux = input.nextLine();

            if(aux.equals("s") || aux.equals("S")){
                System.out.println("ANTES DE AGIR, LEIA COM ATENÇÃO:");
                System.out.println("1) Pressione a tecla Enter para levantar o pistão;");
                System.out.println("2) Aguarde o tempo adequado, conforme as instruções de uso;");
                System.out.println("3) Pressione a tecla Enter uma segunda vez para empurrar o pistão.");
                aux = input.nextLine();
                momentoInicial = System.currentTimeMillis();
                aux = input.nextLine();
                momentoFinal = System.currentTimeMillis();
                duracao = (double)(momentoFinal - momentoInicial) /1000;
                if(duracao>=4.5 && duracao<=5.5){
                    System.out.println("Parabéns, a parede foi explodida com sucesso, e você está intacto!");
                    setAcaoOk(true);
                    parede.setAcaoOk(true);
                } else if(duracao<4.5){
                    System.out.println("Oh não! Você empurrou cedo demais... (" + duracao + " s)");
                    System.out.println("O detonador explode, lhe envolvendo num acidente trágico...");
                    engine.indicaDerrota();
                } else{
                    System.out.println("Oh não! Você empurrou tarde demais... (" + duracao + " s)");
                    System.out.println("O detonador explode, lhe envolvendo num acidente trágico...");
                    engine.indicaDerrota();
                }
            }

            return true;
        }

        return false;
    }
}
