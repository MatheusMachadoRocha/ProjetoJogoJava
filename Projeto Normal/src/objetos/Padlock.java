package objetos;

import java.util.Scanner;

import basicas.Ferramenta;
import basicas.Objeto;
import basicas.Sala;
import ferramentas.Lupa;

public class Padlock extends Objeto {
    private Sala salaTrancada;
    
    public Padlock(Sala salaTrancada){
        super("Padlock", "Uma pequena tranca digital, com uma tela e botões numerados.", "A tela do padlock agora exibe \"Ok!\".");
        this.salaTrancada = salaTrancada;
    }

    @Override
    public boolean usar(Ferramenta f){
        if(f instanceof Lupa){
            if(isAcaoOk()){
                System.out.println("A senha inserida anteriormente aparenta ter sido a correta.");
                return true;
            }

            Scanner input = new Scanner(System.in);
            String senha;

            System.out.println("O padlock parece aguardar a inserção de uma senha de 4 dígitos numéricos.");
            System.out.println("Qual senha deseja inserir?");
            senha = input.nextLine();
            if(senha.equals("7385")){
                System.out.println("A tela exibe: \"Liberado!\".");
                setAcaoOk(true);
                salaTrancada.setTrancada(false);
            } else{
                System.out.println("A tela exibe: \"X\".");
            }

            return true;
        }
        return false;
    }
}
