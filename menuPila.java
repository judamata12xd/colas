import java.util.Scanner;
import java.util.Stack;

public class menuPila {
    public void MenuPilas() {
        Scanner sc = new Scanner(System.in);
        boolean continuar = true;
        metodos m = new metodos();
        Stack<obj> p = new Stack<>();
        int choise = 0, numero = 0;
        while (continuar) {
            System.out.println("Que desea realizar");
            System.out.println("1) llenarPila");
            System.out.println("2) mostrar Pila");
            System.out.println("3) eliminar");
            System.out.println("4) modificar");
            System.out.println("5) Salir");
            choise = m.ValidarEntero(sc);
            switch (choise) {
                case 1:
                    p = m.LLenarPila(p);
                    break;
                case 2:
                    m.MostarPila(p);
                    break;
                case 3:
                    System.out.println("Que numero desea eliminar? ");
                    numero = m.ValidarEntero(sc);
                    p = m.EliminarPila(p, numero);
                    break;
                case 4:
                    p = m.Modificar(p, numero);
                default:
                    continuar = false;
                    break;
            }
        }
    }
}
