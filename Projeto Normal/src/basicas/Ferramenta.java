package basicas;

public abstract class Ferramenta {
    private String nome;
    private boolean usoUnico;

    public Ferramenta(String nome, boolean usoUnico) {
        this.nome = nome;
        this.usoUnico = usoUnico;
    }

    public String getNome() {
        return nome;
    }

    public boolean ehUsoUnico(){
        return usoUnico;
    }
}