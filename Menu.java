import java.util.Scanner;
import java.util.Stack;
import java.util.LinkedList;
import java.util.Queue;






public class Menu {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        metodos m = new metodos();
        Stack<Obj> pila = new Stack<>();
        Queue<Obj> cola = new LinkedList<>();
        LinkedList<Obj> lista = new LinkedList<>();
        boolean seguir = true;
        int opt = 0, numero = 0;
        while (seguir) {
            System.out.println("Bienvenido a la segunda unidad de nacho lee");
            System.out.println("donde mi mamá me mima es más dificil");
            System.out.println("Que desea realizar");
            System.out.println("1) llenarPila");
            System.out.println("2) mostrar Pila");
            System.out.println("3) Modificar Pila");
            System.out.println("4) eliminar");
            System.out.println("5) Salir");
            opt = sc.nextInt();
            switch (opt) {
                case 1:
                    int opcion = 0;
                    System.out.println("Que desea llenar 1) Pila 2) Cola  3) Lista ");
                    opcion = sc.nextInt();
                    switch (opcion) {
                        case 1:
                            m.LLenarPila(pila);
                            break;
                        case 2:
                            m.LLenarCola(cola);
                            break;

                        default:
                            m.LLenarLista(lista);
                            break;
                    }
                    break;



                case 2:
                    int choise = 0;
                    System.out.println("Que desea ver 1) Pila 2) Cola  3) Lista ");
                    choise = sc.nextInt();
                    switch (choise) {
                        case 1:
                            m.MostrarPila(pila);
                            break;
                        case 2:
                            m.MostrarCola(cola);
                            break;

                        default:
                            m.Mostrarlista(lista);
                            break;
                    }
                    break;



                case 3:
                    int eleccion = 0;
                    numero = m.Pedirdato(3);
                    System.out.println("Que desea Modificar 1) Pila 2) Cola  3) Lista ");
                    choise = sc.nextInt();
                    switch (eleccion) {
                        case 1:
                            pila = m.ModificarPila(pila, numero);
                            break;
                        case 2:
                            cola = m.ModificarCola(cola, numero);
                            break;

                        default:
                            lista = m.ModificarLista(lista, numero);
                            break;
                    }





                    break;



                case 4:
                    int selec = 0;
                    System.out.println("Que desea eliminar 1) Pila 2) Cola  3) Lista ");
                    selec = sc.nextInt();
                    switch (selec) {
                        case 1:
                            pila = m.EliminarPila(pila, numero);
                            break;
                        case 2:
                            cola = m.EliminarCola(cola, numero);
                            break;

                        default:
                            lista = m.EliminarLista(lista, numero);
                            break;
                    }
                    break;
                case 5:
                    System.out.println("Gracias por venir ");
                    seguir = false;
                    break;

                default:
                    System.out.println("opciones de 1 a 5");
                    break;
            }

        }
    }
}
