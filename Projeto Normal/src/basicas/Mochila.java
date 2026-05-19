package basicas;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Mochila {
    private Map<String, Ferramenta> ferramentas;

    public Mochila(){
        ferramentas = new HashMap<>();
    }

    public Map<String, Ferramenta> getFerramentas(){
        return ferramentas;
    }

    public void guardarFerramenta(Ferramenta f){
        ferramentas.put(f.getNome(), f);
    }

    public boolean removerFerramenta(String nome){
        if(ferramentas.remove(nome) == null){
            return false;
        }
        return true;
    }

    public Ferramenta getFerramenta(String nome){
        return ferramentas.get(nome);
    }

    public List<String> listarFerramentas(){
        List<String> nomes = new ArrayList<>();
        for (Ferramenta fer : ferramentas.values()) {
            nomes.add(fer.getNome());
        }
        return nomes;
    }

    public boolean isEmpty(){
        return ferramentas.isEmpty();
    }
}
