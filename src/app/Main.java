package app;

import com.empresa.modelos.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Empleado> empleados = new ArrayList<>();

        int opcion;

        do {
            System.out.println("\nSISTEMA DE EMPLEADOS");
            System.out.println("1. Registrar empleado tiempo completo");
            System.out.println("2. Registrar empleado por horas");
            System.out.println("3. Mostrar empleados");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                    System.out.print("Nombre: ");
                    String nombreTC = sc.nextLine();

                    System.out.print("Salario mensual: ");
                    double salario = sc.nextDouble();

                    empleados.add(new EmpleadoTiempoCompleto(nombreTC, salario));
                    System.out.println("Empleado tiempo completo registrado");
                    break;

                case 2:
                    System.out.print("Nombre: ");
                    String nombrePH = sc.nextLine();

                    System.out.print("Horas trabajadas: ");
                    int horas = sc.nextInt();

                    System.out.print("Pago por hora: ");
                    double pago = sc.nextDouble();

                    empleados.add(new EmpleadoPorHoras(nombrePH, horas, pago));
                    System.out.println("Empleado por horas registrado");
                    break;

                case 3:
                    System.out.println("\nLISTA DE EMPLEADOS");

                    if (empleados.isEmpty()) {
                        System.out.println("No hay empleados registrados.");
                    } else {
                        for (Empleado emp : empleados) {
                            System.out.println(emp);
                            System.out.println("Salario: $" + emp.calcularSalario());
                        }
                    }
                    break;

                case 4:
                    System.out.println("Saliendo del sistema");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 4);

        sc.close();
    }
}