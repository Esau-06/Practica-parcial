import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class metodos {
    Scanner sc = new Scanner(System.in);

    public Stack<Obj> LLenarPila(Stack<Obj> p) {
        boolean bandera = true;
        while (bandera) {
            Obj o = new Obj();
            System.out.println("Ingrese el numero");
            o.setNumero(sc.nextInt());
            p.push(o);
            System.out.println("Desea agregar mas numeros 1) si, 2) no");
            int opt = sc.nextInt();
            if (opt == 2) {
                bandera = false;
            }
        }
        return p;
    }

    public Queue<Obj> LLenarCola(Queue<Obj> p) {
        boolean bandera = true;
        while (bandera) {
            Obj o = new Obj();
            System.out.println("Ingrese el numero");
            o.setNumero(sc.nextInt());
            p.offer(o);
            System.out.println("Desea agregar mas numeros 1) si, 2) no");
            int opt = sc.nextInt();
            if (opt == 2) {
                bandera = false;
            }
        }
        return p;
    }

    public LinkedList<Obj> LLenarLista(LinkedList<Obj> p) {
        boolean bandera = true;
        while (bandera) {
            Obj o = new Obj();
            System.out.println("Ingrese el numero");
            o.setNumero(sc.nextInt());
            p.add(o);
            System.out.println("Desea agregar mas numeros 1) si, 2) no");
            int opt = sc.nextInt();
            if (opt == 2) {
                bandera = false;
            }
        }
        return p;
    }

    public void MostrarPila(Stack<Obj> p) {
        for (Obj o : p) {
            System.out.println(" " + o.getNumero());
        }
    }

    public void MostrarCola(Queue<Obj> p) {
        for (Obj o : p) {
            System.out.println(" " + o.getNumero());
        }
    }

    public void Mostrarlista(LinkedList<Obj> p) {
        for (Obj o : p) {
            System.out.println(" " + o.getNumero());
        }
    }

    public int ValidarEntero(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Por favor digite un numero correcto");
            sc.nextLine();
        }
        return sc.nextInt();
    }

    public Double ValidarDecimal(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.println("Por favor digite un numero correcto");
            sc.nextLine();
        }
        return sc.nextDouble();
    }

    public int ValidarRango(int n1, int n2, int numero, Scanner sc) {
        metodos m = new metodos();
        while (numero < n1 || numero > n2) {
            System.out.println("Por favor ingrese un rango de :" + n1 + " hasta " + n2);
            numero = m.ValidarEntero(sc);
        }
        return numero;
    }



    public Stack<Obj> EliminarPila(Stack<Obj> p, int numero) {
        Stack<Obj> Auxp = new Stack<>();
        while (!p.isEmpty()) {
            if(p.peek().getNumero()==numero){
                p.pop();
            }
            else{
                Auxp.push(p.pop());
            }
        }
        while (!Auxp.isEmpty()) {
            p.push(Auxp.pop());
        }
        return p;
    }





    public Queue<Obj> EliminarCola(Queue<Obj> c, int numero) {
        Queue<Obj> Auxp = new LinkedList<>();
        while (!c.isEmpty()) {
            if(c.peek().getNumero()==numero){
                c.remove(numero);
            }
            else{
                Auxp.offer(c.remove());
            }
        }
        while (!Auxp.isEmpty()) {
            c.offer(Auxp.remove());
        }
        return c;
    }

    public LinkedList<Obj> EliminarLista(LinkedList<Obj> p, int numero) {
        LinkedList<Obj> Auxp = new LinkedList<>();
        while (!p.isEmpty()) {
            if(p.peek().getNumero()==numero){
                p.remove();
            }
            else{
                Auxp.offer(p.remove());
            }
        }
        while (!Auxp.isEmpty()) {
            p.offer(Auxp.remove());
        }
        return p;
    }




     public int Pedirdato(int opt) {
        metodos m = new metodos();
        switch (opt) {
            case 1:
                System.out.println("Ingrese El numero a Modificar");
                opt = m.ValidarEntero(sc);
                break;
            case 2:
                System.out.println("Ingrese El nuevo numero Modificado");
                opt = m.ValidarEntero(sc);
                break;
            case 3:
                System.out.println("Eliminar todos repetidos 1, eliminar solo el primero 2");
                opt = m.ValidarEntero(sc);
                break;

            default:
                System.out.println("Ingrese el numero a eliminar");
                opt = m.ValidarEntero(sc);
                break;
        }
        return opt;

    }

    public Stack<Obj> ModificarPila(Stack<Obj> p, int numero) {
        for (Obj o : p) {
            if (o.getNumero() == numero) {
                o.setNumero(sc.nextInt());
            }
        }
        return p;
    }
    public Queue<Obj> ModificarCola(Queue<Obj> p, int numero) {
        for (Obj o : p) {
            if (o.getNumero() == numero) {
                o.setNumero(sc.nextInt());
            }
        }
        return p;
    }
    public LinkedList<Obj> ModificarLista(LinkedList<Obj> p, int numero) {
        for (Obj o : p) {
            if (o.getNumero() == numero) {
                o.setNumero(sc.nextInt());
            }
        }
        return p;
    }



}
