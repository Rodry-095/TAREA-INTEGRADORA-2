public class Medico extends Empleado{
    private String especialidad;
    private int numeroPacientesAtendidos;
    private  double valorConsulta;

    //Metodo constructor heredado
    public Medico(String cedula, String nombre, int edad, String telefono, String correo, String especialidad, int numeroPacientesAtendidos, double valorConsulta){
        super(cedula, nombre, edad, telefono, correo);
        this.especialidad = especialidad;
        this.numeroPacientesAtendidos = numeroPacientesAtendidos;
        this.valorConsulta = valorConsulta;
    }

    //Sobreescritura del metodo calcular pago
    @Override
    public double calcularPago(){
        return numeroPacientesAtendidos * valorConsulta;
    }

    //Sobreescritura del metodo mostrar info
    @Override
    public void mostrarInfo(){
        super.mostrarInfo();
        System.out.println("Especialidad: " + especialidad);
        System.out.println("Pacientes atendidos: " + numeroPacientesAtendidos);
        System.out.println("Valor consulta: " + valorConsulta);
        System.out.println("Pago: " + calcularPago());
    }
}
