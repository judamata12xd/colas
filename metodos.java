import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class metodos {

    Scanner sc = new Scanner(System.in);

    public Stack<obj> LLenarPila(Stack<obj> p) {
        boolean bandera = true;
        metodos m = new metodos();

        while (bandera) {
            obj o = new obj();
            System.out.println("Ingrese el numero");
            o.setNumero(m.ValidarEntero(sc));
            p.push(o);
            System.out.println("Desea mas numeros si no porque 1 si 2 chao");
            int opt = m.ValidarEntero(sc);
            opt = m.ValidarRango(1, 2, opt);
            if (opt == 2) {
                bandera = false;
            }
        }
        return p;
    }

    public Queue<obj> LLenarCola(Queue<obj> p) {
        boolean bandera = true;
        metodos m = new metodos();

        while (bandera) {
            obj o = new obj();
            System.out.println("Ingrese el numero");
            o.setNumero(m.ValidarEntero(sc));
            p.offer(o);
            System.out.println("Desea mas numeros si no porque 1 si 2 chao");
            int opt = m.ValidarEntero(sc);
            opt = m.ValidarRango(1, 2, opt);
            if (opt == 2) {
                bandera = false;
            }
        }
        return p;
    }

    public LinkedList<obj> LLenarLista(LinkedList<obj> p) {
        boolean bandera = true;

        while (bandera) {
            obj o = new obj();
            System.out.println("Ingrese el numero");
            o.setNumero(sc.nextInt());
            p.add(o);
            System.out.println("Desea mas numeros si no porque 1 si 2 chao");
            int opt = sc.nextInt();
            if (opt == 2) {
                bandera = false;
            }
        }
        return p;
    }

    public void MostarPila(Stack<obj> p) {
        for (obj o : p) {
            System.out.println("su numero es: " + o.getNumero());

        }
    }

    public void MostarCola(Queue<obj> p) {
        for (obj o : p) {
            System.out.println("su numero es: " + o.getNumero());

        }
    }

    public void MostarLista(LinkedList<obj> p) {
        for (obj o : p) {
            System.out.println("su numero es: " + o.getNumero());

        }
    }

    public int ValidarEntero(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Por favor digite un numero");
            sc.nextLine();
        }
        return sc.nextInt();
    }

    public Double ValidarDecimal(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.println("Por favor digite un numero");
            sc.nextLine();
        }
        return sc.nextDouble();
    }

    public int ValidarRango(int n1, int n2, int numero) {
        metodos m = new metodos();
        while (numero < n1 || numero > n2) {
            System.out.println("Por favor ingrese un rango de :" + n1 + " hasta " + n2);
            numero = m.ValidarEntero(sc);
        }
        return numero;
    }

    public Stack<obj> EliminarPila(Stack<obj> p, int numero) {
        p.removeIf(o -> o.getNumero() == numero);
        return p;
    }

    public Queue<obj> EliminarCola(Queue<obj> p, int numero) {
        p.removeIf(o -> o.getNumero() == numero);
        return p;
    }

    public Stack<obj> Modificar(Stack<obj> p, int numero) {
        metodos m = new metodos();
        for (obj o : p) {
            if (o.getNumero() == numero) {
                o.setNumero(m.ValidarEntero(sc));
            }
        }
        return p;
    }

}
