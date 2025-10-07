import java.util.Scanner;
import java.util.Random;

//  NODO 
class Node {
    String name;
    int score;
    Node next;
    Node prev;

    public Node(String name, int score) {
        this.name = name;
        this.score = score;
        this.next = null;
        this.prev = null;
    }
}

// LISTA DOBLEMENTE ENLAZADA 
class DoublyLinkedList {
    private Node head;
    private Node tail;

    public DoublyLinkedList() {
        head = null;
        tail = null;
    }

    // Insertar en orden descendente por puntaje
    public void insertOrdered(String name, int score) {
        Node newNode = new Node(name, score);

        if (head == null) {
            head = tail = newNode;
        } else if (score > head.score) {
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null && current.next.score > score) {
                current = current.next;
            }
            newNode.next = current.next;
            if (current.next != null) {
                current.next.prev = newNode;
            } else {
                tail = newNode;
            }
            newNode.prev = current;
            current.next = newNode;
        }
    }

    // Mostrar los 5 mejores jugadores
    public void showTop5() {
        System.out.println("\n TOP 5 JUGADORES ");
        Node current = head;
        int count = 1;

        while (current != null && count <= 5) {
            System.out.println(count + ". " + current.name + " - " + current.score + " pts");
            current = current.next;
            count++;
        }

        if (head == null) {
            System.out.println("No hay jugadores aún.");
        }
    }
}

//  JUEGO 
public class Juego {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        DoublyLinkedList ranking = new DoublyLinkedList();

        boolean jugarDeNuevo = true;

        while (jugarDeNuevo) {
            System.out.println(" Bienvenido al juego de SUMAS RÁPIDAS ");
            System.out.print("Ingresa tu nombre: ");
            String nombre = scanner.nextLine();

            int puntaje = 0;
            int tiempo = 10; // segundos por suma
            boolean continuar = true;

            for (int nivel = 1; continuar; nivel++) {
                System.out.println("\n NIVEL " + nivel + " - Tiempo por suma: " + tiempo + " segundos ");

                for (int i = 1; i <= 5; i++) {
                    int num1 = random.nextInt(50);
                    int num2 = random.nextInt(50);
                    int resultado = num1 + num2;

                    System.out.println("Suma #" + i + ": ¿Cuánto es " + num1 + " + " + num2 + "?");
                    long inicio = System.currentTimeMillis();

                    String input = scanner.nextLine();

                    //  Valida si escribió un número 
                    boolean esNumero = true;
                    for (int j = 0; j < input.length(); j++) {
                        if (!Character.isDigit(input.charAt(j))) {
                            esNumero = false;
                            break;
                        }
                    }

                    long fin = System.currentTimeMillis();
                    long tiempoUsado = (fin - inicio) / 1000; // segundos

                    if (!esNumero) {
                        System.out.println(" Valor inválido. Debes escribir un número.");
                        continuar = false;
                        break;
                    }

                    if (tiempoUsado > tiempo) {
                        System.out.println(" Se acabó el tiempo.");
                        continuar = false;
                        break;
                    }

                    int respuesta = Integer.parseInt(input);

                    if (respuesta == resultado) {
                        puntaje += 100;
                        System.out.println(" Correcto! +100 puntos (Total: " + puntaje + ")");
                    } else {
                        System.out.println(" Incorrecto. El resultado era " + resultado);
                        continuar = false;
                        break;
                    }
                }

                if (continuar) {
                    tiempo -= 2;
                    if (tiempo < 2) tiempo = 2; // mínimo 2 segundos
                    System.out.println("Nivel completado. ¡Pasas al siguiente!");
                }
            }

            System.out.println("\nJuego terminado, " + nombre + ". Tu puntaje final es: " + puntaje + " puntos.");
            ranking.insertOrdered(nombre, puntaje);
            ranking.showTop5();

            System.out.print("\n¿Deseas jugar de nuevo? (s/n): ");
            String respuesta = scanner.nextLine();
            if (!respuesta.equalsIgnoreCase("s")) {
                jugarDeNuevo = false;
            }
        }

        System.out.println("\nGracias por jugar ");
        scanner.close();
    }
}