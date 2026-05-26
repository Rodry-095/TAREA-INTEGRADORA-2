public class Empleado {
    private String cedula;
    private String nombre;
    private int edad;
    private String telefono;
    private String correo;

    //Constructor propio de empleado
    public Empleado(String cedula, String nombre, int edad, String telefono, String correo){
        this.cedula = cedula;
        this.nombre = nombre;
        this.edad = edad;
        this.telefono = telefono;
        this.correo = correo;
    }

    //GETS
    public String getCedula(){
        return cedula;
    }

    //Metodo normal para mostrar la informacion
    public void mostrarInfo(){
        System.out.println("Nombre del paciente: " + nombre);
        System.out.println("Cedula: " + cedula);
        System.out.println("Edad: " + edad);
        System.out.println("Telefono: " + telefono);
        System.out.println("Correo: " + correo);
    }

    //Metodo general de la clase
    public double calcularPago(){
        return 0;
    }
}
