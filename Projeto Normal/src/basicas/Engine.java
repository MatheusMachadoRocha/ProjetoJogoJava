package basicas;

import java.util.Arrays;
import java.util.Scanner;

public abstract class Engine {
    private Mochila mochila;
    private Sala salaCorrente;
    private boolean fim;
    private boolean escapou;
    
    public Engine() {
        this.mochila = new Mochila();
        this.salaCorrente = null;
        this.fim = false;
        this.escapou = false;
        criaCenario();
    }

    public Mochila getMochila(){
        return mochila;
    }

    public Sala getSalaCorrente() {
        return salaCorrente;
    }

    public void setSalaCorrente(Sala sala) {
        this.salaCorrente = sala;
    }

    public void indicaDerrota(){
        this.fim = true;
    }

    public void indicaEscape(){
        this.fim = true;
        this.escapou = true;
    }

    public void joga() {
        System.out.println("\n" + getTextoIntrodutorio() + "\n");
        System.out.println("Obs: Use o comando \"Ajuda\" para aprender os comandos.");
        Scanner scanner = new Scanner(System.in);
        while (!fim) {
            System.out.println("-------------------------");
            System.out.println(salaCorrente.textoDescricao());
            System.out.print("O que você deseja fazer? ");
            String acao = scanner.nextLine();
            String[] tokens = acao.split(" ");
            tokens = corrigeMaiusculasMinusculas(tokens);
            System.out.println(".\n.\n.\n.\n.");
            try{
                switch (tokens[0]) {
                    case "Fim":
                        fim = true;
                        break;

                    case "Pega":
                        Ferramenta aux = salaCorrente.pega(tokens[1]);
                        if(aux == null){
                            System.out.println("Ferramenta " + tokens[1] + " não encontrada.");
                        } else{
                            mochila.guardarFerramenta(aux);
                            System.out.println("Ok! Ferramenta " + tokens[1] + " guardada!");
                        }
                        break;

                    case "Inventário":
                        if(mochila.isEmpty()){
                            System.out.println("Inventário vazio.");
                        } else{
                            for (String nomeFerramenta : mochila.listarFerramentas()) {
                                System.out.println(nomeFerramenta);
                            }
                        }
                        break;

                    case "Usa": //usa <ferramenta> <objeto>
                        Ferramenta f = mochila.getFerramenta(tokens[1]);
                        if(f == null){
                            System.out.println("Você não possui a ferramenta " + tokens[1] + ".");
                        }

                        if (salaCorrente.usa(tokens[2], f)) {
                            if(f.ehUsoUnico()){
                                mochila.removerFerramenta(tokens[1]);
                                System.out.println(tokens[1] + " removido do inventário.");
                            }
                        } else {
                            System.out.println("Não é possível usar " + tokens[1] + " em " + tokens[2]);
                        }
                        break;

                    case "Entra":
                        Sala novaSala = salaCorrente.sai(tokens[1]);
                        if (novaSala == null) {
                            System.out.println("Sala desconhecida ...");
                        } else if (novaSala.isTrancada()){
                            System.out.println("A passagem para " + novaSala.getNome() + " parece estar trancada...");
                        } else {
                            salaCorrente = novaSala;
                        }
                        break;

                    case "Ajuda":
                        System.out.println("Lista de comandos:");
                        System.out.println("Pegar ferramenta: Pega <Nome da ferramenta>");
                        System.out.println("Visualizar inventário: Inventário");
                        System.out.println("Usar ferramenta: Usa <Nome da ferramenta> <Nome do objeto-alvo>");
                        System.out.println("Trocar de sala: Entra <Nome da sala-destino>");
                        System.out.println("Encerrar jogo: Fim");
                        System.out.println("*Dica: A lupa pode ser útil para inspecionar objetos!");
                        break;
                        
                    case "/debug":
                        debug(tokens[1]);
                        break;

                    default:
                        System.out.println("Comando desconhecido: " + tokens[0]);
                }
            } catch(ArrayIndexOutOfBoundsException e){
                if(tokens.length != 0){
                    System.out.println("Formato inadequado para o comando \"" + tokens[0] + "\".");
                } else{
                    System.out.println("Comando inserido é vazio.");
                }
                System.out.println("Use o comando \"Ajuda\" para aprender os comandos.");
            }
        }

        if(escapou){
            eventoPosEscape();
        }
        System.out.println("Jogo encerrado!");
        scanner.close();
    }

    private String[] corrigeMaiusculasMinusculas(String[] strings){
        return Arrays.stream(strings)
                .map(s -> {
                        switch (s.length()) {
                            case 0:
                                return "";
                            case 1:
                                return Character.toUpperCase(s.charAt(0)) + "";
                            default:
                                return Character.toUpperCase(s.charAt(0)) + s.substring(1).toLowerCase();
                        }
                })
                .toArray(size -> new String[size]);
    }

    public abstract String getTextoIntrodutorio();
    public abstract void criaCenario();
    public abstract void debug(String comando);
    public abstract void eventoPosEscape();
}