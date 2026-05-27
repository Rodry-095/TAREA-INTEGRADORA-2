//Sistema de gestion personal para una clinica privada
import java.util.Scanner;

//Sistema de gestion personal para una clinica privada
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        EmpleadoServicio servicio = new EmpleadoServicio();

        int opcion = 0;
        do {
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
                switch (opcion){

                    //Caso numero 1
                    case 1:
                        System.out.println("Cedula:");
                        String cedulaM = sc.nextLine();

                        System.out.println("Nombre:");
                        String nombreM = sc.nextLine();

                        System.out.println("Edad:");
                        int edadM = Integer.parseInt(sc.nextLine());

                        System.out.println("Telefono:");
                        String telefonoM = sc.nextLine();

                        System.out.println("Correo:");
                        String correoM = sc.nextLine();

                        System.out.println("Especialidad:");
                        String especialidad = sc.nextLine();

                        System.out.println("Pacientes atendidos:");
                        int pacientes = Integer.parseInt(sc.nextLine());

                        System.out.println("Valor consulta:");
                        double valorConsulta = Double.parseDouble(sc.nextLine());

                        Medico medico = new Medico(cedulaM, nombreM, edadM, telefonoM, correoM, especialidad, pacientes, valorConsulta);
                        servicio.registrarMedico(medico);
                        break;

                    //Caso numero 2.
                    case 2:
                        System.out.println("Cedula:");
                        String cedulaA = sc.nextLine();

                        System.out.println("Nombre:");
                        String nombreA = sc.nextLine();

                        System.out.println("Edad:");
                        int edadA = Integer.parseInt(sc.nextLine());

                        System.out.println("Telefono:");
                        String telefonoA = sc.nextLine();

                        System.out.println("Correo:");
                        String correoA = sc.nextLine();

                        System.out.println("Departamento:");
                        String departamento = sc.nextLine();

                        System.out.println("Horas trabajadas:");
                        int horas = Integer.parseInt(sc.nextLine());

                        System.out.println("Valor por hora:");
                        double valorHora = Double.parseDouble(sc.nextLine());

                        Administrativo admin = new Administrativo(cedulaA,nombreA,edadA,telefonoA,correoA,departamento,horas,valorHora);
                        servicio.registrarAdministrativo(admin);
                        break;

                    //Caso numero 3.
                    case 3:
                        servicio.mostrarEmpleados();
                        break;

                    //Caso numero 4
                    case 4:
                        System.out.println("Ingrese cedula:");
                        String buscar = sc.nextLine();

                        Empleado encontrado = servicio.buscarCedula(buscar);

                        if (encontrado != null) {
                            encontrado.mostrarInfo();
                        } else {
                            System.out.println("Registro no encontrado.");
                        }
                        break;

                    //Caso numero 5.
                    case 5:
                        System.out.println("Cedula a reemplazar:");
                        String cedulaR = sc.nextLine();

                        System.out.println("Nuevo nombre:");
                        String nombreR = sc.nextLine();

                        System.out.println("Nueva edad:");
                        int edadR = Integer.parseInt(sc.nextLine());

                        System.out.println("Nuevo telefono:");
                        String telefonoR = sc.nextLine();

                        System.out.println("Nuevo correo:");
                        String correoR = sc.nextLine();

                        Empleado nuevo = new Empleado(cedulaR,nombreR,edadR,telefonoR,correoR);
                        servicio.reemplazarEmpleado(cedulaR, nuevo);
                        break;

                    //Caso numero 6.
                    case 6:
                        System.out.println("Cedula a eliminar:");
                        String eliminar = sc.nextLine();
                        servicio.eliminarEmpleado(eliminar);
                        break;

                    //Caso numero 7
                    case 7:
                        servicio.calcularPagos();
                        break;

                    //caso numero 8.
                    case 8:
                        servicio.mostrarEstadisticas();
                        break;

                    //caso numero 9.
                    case 9:
                        System.out.println("Saliendo del sistema...");
                        break;

                    default:
                        System.out.println("Error: opcion invalida.");
                }
            } catch (Exception e) {
                System.out.println("Error: opcion invalida.");
            }
        } while (opcion != 9);
        sc.close();
    }
}