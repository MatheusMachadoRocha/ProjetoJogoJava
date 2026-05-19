package basicas;

import java.util.HashMap;
import java.util.Map;

public abstract class Sala {
    private String nome;
    private Map<String, Objeto> objetos;
    private Map<String, Ferramenta> ferramentas;
    private Map<String, Sala> portas;
    private boolean trancada;

    public Sala(String nome, boolean trancada) {
        this.nome = nome;
        this.objetos = new HashMap<>();
        this.ferramentas = new HashMap<>();
        this.portas = new HashMap<>();
        this.trancada = trancada;
    }

    public String getNome() {
        return nome;
    }

    public Map<String, Objeto> getObjetos() {
        return objetos;
    }

    public Map<String, Ferramenta> getFerramentas() {
        return ferramentas;
    }

    public Map<String, Sala> getPortas() {
        return portas;
    }

    public boolean isTrancada(){
        return trancada;
    }

    public void setTrancada(boolean trancada){
        this.trancada = trancada;
    }

    public String objetosDisponiveis() {
        StringBuilder aux = new StringBuilder();
        for (Objeto obj : objetos.values()) {
            aux.append("\n    " + obj.getNome() + ": " + obj.getDescricao());
        }
        return aux.toString();
    }

    public String ferramentasDisponiveis() {
        StringBuilder aux = new StringBuilder();
        for (Ferramenta fer : ferramentas.values()) {
            aux.append("\n    " + fer.getNome());
        }
        return aux.toString();
    }

    public String portasDisponiveis() {
        StringBuilder aux = new StringBuilder();
        for (Sala sala : portas.values()) {
            aux.append("\n    " + sala.getNome());
        }
        return aux.toString();
    }

    public Ferramenta pega(String nomeFerramenta) {
        return ferramentas.remove(nomeFerramenta);
    }

    public Sala sai(String porta) {
        return portas.get(porta);
    }

    public String textoDescricao() {
        StringBuilder descricao = new StringBuilder("Você está no " + nome + "\n");
        descricao.append(objetos.isEmpty() ? "Não há objetos na sala\n" : "Objetos: " + objetosDisponiveis() + "\n");
        descricao.append(ferramentas.isEmpty() ? "Não há ferramentas na sala\n" : "Ferramentas: " + ferramentasDisponiveis() + "\n");
        descricao.append("Portas: " + portasDisponiveis() + "\n");
        return descricao.toString();
    }

    public boolean usa(String nomeObjetoAlvo, Ferramenta f){
        if (!getObjetos().containsKey(nomeObjetoAlvo)) {
            return false;
        }
        Objeto objetoAlvo = getObjetos().get(nomeObjetoAlvo);
        return objetoAlvo.usar(f);
    }
}
