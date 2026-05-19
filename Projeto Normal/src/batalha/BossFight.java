package batalha;
import java.util.Scanner;
public class BossFight {
    // public static void main (String args[]) {
    //     Boss boss = new Boss();
    //     PersonagemPrincipal pp = new PersonagemPrincipal();
    //     Scanner s = new Scanner (System.in); 
    //     while (boss.getVida() != 0 && pp.getVida() != 0) {
    //         System.out.println("O que deseja fazer?");
    //         System.out.println("atk = ataque\ndfs = defesa");
    //         String escolha = s.nextLine();
    //         if (escolha.equalsIgnoreCase("atk")) {
    //             boss.receiveDmg(pp.getDmg(true));
    //         }
    //         if (escolha.equalsIgnoreCase("dfs")) {
    //             pp.getShield();
    //         }
    //         System.out.println("\nTurno do boss:\n\n");
    //         if (boss.action() == 0) {
    //             pp.receiveDmg(boss.getDmg(false));
    //             System.out.println("O boss tentou atacar!");
    //         } else {
    //             System.out.println("O boss se protegeu!");
    //             boss.getShield();
    //         }
    //         System.out.println("HP: " + pp.getVida() + "\nBoss: " + boss.getVida());
    //         System.out.println("\nTurno do personagem\n\n");
    //     }
    //     if (boss.getVida() == 0 && pp.getVida() != 0) {
    //         System.out.println("Você venceu!");
    //     } else if (pp.getVida() == 0) {
    //         System.out.println("Você morreu.");
    //     }
    //     s.close();
    // }

    public void fight (boolean faca) {
        Boss boss = new Boss();
        PersonagemPrincipal pp = new PersonagemPrincipal(faca);
        Scanner s = new Scanner (System.in); 
        String escolha;
        while (boss.getVida() != 0 && pp.getVida() != 0) {
            do {
                System.out.println("O que deseja fazer?");
                System.out.println("atk = ataque\ndfs = defesa");
                escolha = s.nextLine();
            } while (!escolha.equalsIgnoreCase("atk") && !escolha.equalsIgnoreCase("dfs"));
            
            if (escolha.equalsIgnoreCase("atk")) {
                boss.receiveDmg(pp.getDmg());
            }
            if (escolha.equalsIgnoreCase("dfs")) {
                pp.getShield();
            }
            System.out.println("\nTurno do boss:\n\n");
            if (boss.action() == 0) {
                pp.receiveDmg(boss.getDmg());
                System.out.println("O boss tentou atacar!");
            } else {
                System.out.println("O boss se protegeu!");
                boss.getShield();
            }
            System.out.println("HP: " + pp.getVida() + "\nBoss: " + boss.getVida());
            System.out.println("\nTurno do personagem\n\n");
        }
        if (boss.getVida() == 0 && pp.getVida() != 0) {
            System.out.println("Você venceu!");
        } else if (pp.getVida() == 0) {
            System.out.println("Você morreu.");
        }
        s.close();
    }
}
