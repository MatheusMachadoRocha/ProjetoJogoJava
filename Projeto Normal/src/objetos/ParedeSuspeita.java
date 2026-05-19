package objetos;

import java.util.Scanner;

import basicas.Engine;
import basicas.Ferramenta;
import basicas.Objeto;
import ferramentas.Dinamite;
import ferramentas.Lupa;

public class ParedeSuspeita extends Objeto {
    private Engine engine;
    
    public ParedeSuspeita(Engine engine){
        super("Parede_suspeita", "Uma parede rachada, com um detonador próximo.", "Após a explosão, uma porta misteriosa está à mostra...");
        this.engine = engine;
    }

    public boolean usar(Ferramenta f){
        if(f instanceof Dinamite){
            System.out.println("\"Não posso utilizar o dinamite diretamente aqui, precisarei de algum dispositivo...\"");
            return false;
        }
        if(f instanceof Lupa){
            if(!isAcaoOk()){
                System.out.println("\"Algo me diz que estas rachaduras escondem um segredo...\"");
            } else{
                Scanner input = new Scanner(System.in);
                String escolha;
                System.out.println("A explosão revelou uma porta misteriosa...");
                System.out.println("Tem certeza de que deseja descobrir o que há além dela??? (Digite S ou N)");
                escolha = input.nextLine();
                if(escolha.equals("s") || escolha.equals("S")){
                    System.out.println("Você abre a porta misteriosa e a atravessa.");
                    engine.indicaEscape();
                }
            }

            return true;
        }

        return false;
    }
}
