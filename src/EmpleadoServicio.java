import java.util.ArrayList;
public class EmpleadoServicio {
    private ArrayList <Empleado> empleados = new ArrayList<>();

    //Ahora se creara un metodo para mostrar los empleados aplicando lista (READ)
    public void mostrarEmpleados(){
        if(empleados.isEmpty()){
            System.out.println("No hay empleados registrados.");
            return;
        }
        for(Empleado e : empleados){
            e.mostrarInfo();  //Polimorfimso dinamico
            System.out.println("-------------------------------");
        }
    }

    //Ahora vamos con el metodo para registrar empleados (CREATE)
    //Registrar medico
    public void registrarMedico(Medico medico){
        empleados.add(medico);
        System.out.println("Medico registrado exitosamente.");
    }

    //Registrar administrativo
    public void registrarAdministrativo(Administrativo administrativo){
        empleados.add(administrativo);
        System.out.println("Administrativo registrado correctamente.");
    }

    //Ahora vamos con SEARCH, opcion 4 menu
    public Empleado buscarCedula(String cedula){
        for(Empleado e : empleados){
            if(e.getCedula().equals(cedula)){
                return e;
            }
        }
        return null;
    }

    //Realizamos el reemplazo de empleados (UPDATE)
    public void reemplazarEmpleado(String cedula, Empleado nuevoEmpleado){
        for(int i = 0; i<empleados.size(); i++){
            if(empleados.get(i).getCedula().equals(cedula)){
                empleados.set(i, nuevoEmpleado);
                System.out.println("Empleado registrado correctamente.");
            }
        }

        System.out.println("Registro no encontrado.");
    }

    //Ahora realizamos DELETE
    public void eliminarEmpleado(String cedula){
        for(int i = 0; i<empleados.size(); i++){
            if(empleados.get(i).getCedula().equals(cedula)){
                empleados.remove(i);
                System.out.println("Empleado eliminado correctamente.");
            }
        }
        System.out.println("Registro no encontradio.");
    }
}

