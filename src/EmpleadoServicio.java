import java.util.ArrayList;
public class EmpleadoServicio {
    private ArrayList <Empleado> empleados = new ArrayList<>();

    //Ahora se creara un metodo para mostrar los empleados aplicando lista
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
}

