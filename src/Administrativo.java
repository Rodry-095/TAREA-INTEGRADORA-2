public class Administrativo extends Empleado{
    private String departamento;
    private int horasTrabajadas;
    private double valorHora;

    //Metodo constructor heredado
    public Administrativo(String cedula, String nombre, int edad, String telefono, String correo, String departamento, int horasTrabajadas, double valorHora){
        super(cedula, nombre, edad, telefono, correo);
        this.departamento = departamento;
        this.horasTrabajadas = horasTrabajadas;
        this.valorHora = valorHora;
    }

    //Sobreescritura del metodo calcular pago
    @Override
    public  double calcularPago(){
        return horasTrabajadas * valorHora;
    }

    //Sobreescritura del metodo mostrar info
    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Departamento: " + departamento);
        System.out.println("Horas trabajadas: " + horasTrabajadas);
        System.out.println("Valor por hora: " + valorHora);
        System.out.println("Pago: " + calcularPago());
    }
}
