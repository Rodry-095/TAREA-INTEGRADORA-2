//Sistema de gestion personal para una clinica privada
import java.util.Scanner;
public class Main{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        EmpleadoServicio servicio = new EmpleadoServicio();
        int opcion = 0;
        do{
            System.out.println("------CLINICA BUENA SALUD------");
            System.out.println("1.- Registrar medico");
            System.out.println("2.- Registrar administrativo");
            System.out.println("3.- Mostrar empleados");
            System.out.println("4.- Buscar por cedula");
            System.out.println("5.- Reemplazar informacion");
            System.out.println("6.- Eliminar registro");
            System.out.println("7.- Calcular pagos");
            System.out.println("8.- Mostrar estadisticas");
            System.out.println("9.- Salir");

            try{
                opcion = Integer.parseInt(sc.nextLine());
                switch(opcion){
                    case 1:
                        System.out.println("Registrar medico");
                        break;
                    case 2:
                        System.out.println("Registrar administrativo");
                        break;
                    case 3:
                        servicio.mostrarEmpleados();
                        break;
                    case 4:
                        System.out.println("Buscar por cedula");
                        break;
                    case 5:
                        System.out.println("Reemplazar informacion");
                        break;
                    case 6:
                        System.out.println("Eliminar registro");
                        break;
                    case 7:
                        servicio.calcularPagos();
                        break;
                    case 8:
                        servicio.mostrarEstadisticas();
                        break;
                    case 9:
                        System.out.println("Saliendo del sistema...");
                        break;
                    default:
                        System.out.println("Error: opcion invalida");
                }
            }
            catch(Exception e){
                System.out.println("Error: opcion invalida.");
            }
        }while(opcion != 9);
    }
}