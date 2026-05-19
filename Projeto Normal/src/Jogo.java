import basicas.Engine;
import basicas.Mochila;
import basicas.Sala;
import batalha.BossFight;
import ferramentas.Faca;
import ferramentas.Vela;
import salas.Corredor;
import salas.SalaAltarVelas;
import salas.SalaHexagonal;
import salas.SalaInicial;
import salas.SalaSecreta;
import salas.SalaSemiCircular;

public class Jogo extends Engine {
    
    public Jogo(){
        super();
    }

    @Override
    public void criaCenario(){
        //Instancia salas
        SalaHexagonal salaHexagonal = new SalaHexagonal(this);
        SalaAltarVelas salaAltarVelas = new SalaAltarVelas(salaHexagonal, this);
        SalaInicial salaInicial = new SalaInicial(salaAltarVelas, this);
        SalaSecreta salaSecreta = new SalaSecreta();
        Corredor corredor = new Corredor(salaSecreta);
        SalaSemiCircular salaSemiCircular = new SalaSemiCircular(this);

        //Concecta as salas
        salaInicial.getPortas().put(salaAltarVelas.getNome(), salaAltarVelas);
        salaAltarVelas.getPortas().put(salaInicial.getNome(), salaInicial);
        salaAltarVelas.getPortas().put(corredor.getNome(), corredor);
        corredor.getPortas().put(salaAltarVelas.getNome(), salaAltarVelas);
        corredor.getPortas().put(salaSecreta.getNome(), salaSecreta);
        corredor.getPortas().put(salaHexagonal.getNome(), salaHexagonal);
        corredor.getPortas().put(salaSemiCircular.getNome(), salaSemiCircular);
        salaSecreta.getPortas().put(corredor.getNome(), corredor);
        salaHexagonal.getPortas().put(corredor.getNome(), corredor);
        salaSemiCircular.getPortas().put(corredor.getNome(), corredor);

        //Define sala inicial
        setSalaCorrente(salaInicial);
    }

    @Override
    public String getTextoIntrodutorio(){
        return "Você acorda numa sala desconhecida, apesar de não se lembrar sequer de ter dormido...";
    }

    @Override
    public void debug(String comando){
        switch (comando) {
            case "Getvelas": //Adiciona 5 velas ao inventário
                for(int i=6; i<11; i++){
                    getMochila().guardarFerramenta(new Vela(i));
                }
                break;
        
            case "Desbloqueia": //Desbloqueia salas adjacentes
                for (Sala s : getSalaCorrente().getPortas().values()) {
                    s.setTrancada(false);
                }
                break;

            case "Bossfight": //Pula diretamente à bossfight
                indicaEscape();
                break;

            default:
                System.out.println("Este debug não existe.");
                break;
        }
    }

    @Override
    public void eventoPosEscape(){
        BossFight bf = new BossFight();
        System.out.println("Numa sala escura, várias luzes nas paredes se acendem. Um homem louco bloqueia no seu caminho.");
        System.out.println("\nINICIO DA LUTA\n");
        boolean temFaca = getMochila().getFerramentas().values().stream().anyMatch(f -> f instanceof Faca);
        bf.fight(temFaca);
    }
}
