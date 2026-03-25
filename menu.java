import java.util.Scanner;

public class menu {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        metodos m = new metodos();
        menuPila mp = new menuPila();
        menuCola mc = new menuCola();
        boolean seguir = true;
        int opt = 0;
        while (seguir) {
            System.out.println("Que desea realizar");
            System.out.println("1) Mostar menu de pila");
            System.out.println("2) mostra menu de cola");
            System.out.println("3) Salir");
            opt = m.ValidarEntero(sc);
            switch (opt) {
                case 1:
                    mp.MenuPilas();
                    break;
                case 2:
                    mc.MenuCola();
                default:
                    System.out.println("chao xd ");
                    break;
            }
        }
    }
}
