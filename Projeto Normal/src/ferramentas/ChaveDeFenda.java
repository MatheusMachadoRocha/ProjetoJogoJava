package ferramentas;

import basicas.Ferramenta;

public class ChaveDeFenda extends Ferramenta {
    
    private int usos;
    private int usosMax;
    private boolean quebrou;

    public ChaveDeFenda(int usosMax){
        super("Chave_de_fenda", false);
        this.usos = 0;
        this.usosMax = usosMax;
        this.quebrou = false;
    }    

     public int getUsosChave(){
        return usos;
    }

     public void setUsoChave(int usos){
        this.usos = usos;
    }

    public int getUsosMax(){
        return usosMax;
    } 

    public boolean usoChave(int qtdeParafusos){
        if(this.usos + qtdeParafusos < this.usosMax){
            this.usos = this.usos + qtdeParafusos;
            return true;
        }
        else{
            if(this.usos + qtdeParafusos == this.usosMax){
                this.quebrou = true;
                this.usos = this.usos + qtdeParafusos;
                return true;
            }
            else{
                this.quebrou = true;
                return false;
            }
        }
    }
}
