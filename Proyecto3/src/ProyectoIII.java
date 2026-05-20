import java.util.Scanner;

public class ProyectoIII {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MatrizOrtogonal matriz = new MatrizOrtogonal();

        int opcion;

        do {

            System.out.println("\n===== MATRIZ ORTOGONAL =====");
            System.out.println("1. Insertar vehiculo");
            System.out.println("2. Buscar vehiculo");
            System.out.println("3. Eliminar vehiculo");
            System.out.println("4. Mostrar matriz");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:

                    System.out.print("Fila: ");
                    int fila = sc.nextInt();

                    System.out.print("Columna: ");
                    int columna = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Placa: ");
                    String placa = sc.nextLine();

                    System.out.print("Color: ");
                    String color = sc.nextLine();

                    System.out.print("Linea: ");
                    String linea = sc.nextLine();

                    System.out.print("Modelo: ");
                    int modelo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Propietario: ");
                    String propietario = sc.nextLine();

                    Vehiculo vehiculo = new Vehiculo(
                            placa,
                            color,
                            linea,
                            modelo,
                            propietario
                    );

                    matriz.insertar(fila, columna, vehiculo);

                    break;

                case 2:

                    System.out.print("Ingrese dato a buscar: ");
                    String dato = sc.nextLine();

                    matriz.buscar(dato);

                    break;

                case 3:

                    System.out.print("Ingrese placa a eliminar: ");
                    String eliminar = sc.nextLine();

                    matriz.eliminar(eliminar);

                    break;

                case 4:

                    matriz.mostrar();

                    break;

                case 5:

                    System.out.println("Saliendo del sistema...");
                    break;

                default:

                    System.out.println("Opcion invalida.");
            }

        } while (opcion != 5);

        sc.close();
    }
}