import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class menuCola {
    public void MenuCola() {
        Scanner sc = new Scanner(System.in);
        boolean continuar = true;
        metodos m = new metodos();
        Queue<obj> p = new LinkedList<>();
        int choise = 0, numero = 0;
        while (continuar) {
            System.out.println("Que desea realizar");
            System.out.println("1) llenarCola");
            System.out.println("2) mostrar cola");
            System.out.println("3) eliminar");
            System.out.println("4) Salir");
            choise = m.ValidarEntero(sc);
            switch (choise) {
                case 1:
                    p = m.LLenarCola(p);
                    break;
                case 2:
                    m.MostarCola(p);
                    break;
                case 3:
                    System.out.println("Que numero desea eliminar? ");
                    numero = m.ValidarEntero(sc);
                    p = m.EliminarCola(p, numero);
                    break;
                default:
                    continuar = false;
                    break;
            }
        }
    }

}
