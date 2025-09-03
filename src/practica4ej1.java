/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Administrador
 */
// Clase Empleado
class Empleado {
    // Atributos
    private int id;
    private String nombre;
    private String puesto;
    private double salario;

    // Atributos estáticos
    private static int totalEmpleados = 0;
    private static int contadorId = 1; // para IDs automáticos

    // Constructor 1: recibe todos los atributos
    public Empleado(int id, String nombre, String puesto, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        totalEmpleados++;
    }

    // Constructor 2: solo nombre y puesto
    public Empleado(String nombre, String puesto) {
        this.id = contadorId++;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = 50000; // salario por defecto
        totalEmpleados++;
    }

    // Método sobrecargado: porcentaje
    public void actualizarSalario(double porcentaje) {
        this.salario += this.salario * (porcentaje / 100);
    }

    // Método sobrecargado: cantidad fija
    public void actualizarSalario(int cantidadFija) {
        this.salario += cantidadFija;
    }

    // toString()
    @Override
    public String toString() {
        return "Empleado{" +
                "ID=" + id +
                ", Nombre='" + nombre + '\'' +
                ", Puesto='" + puesto + '\'' +
                ", Salario=" + salario +
                '}';
    }

    // Método estático
    public static int mostrarTotalEmpleados() {
        return totalEmpleados;
    }
}

// Clase principal con main
public class practica4ej1 {
    public static void main(String[] args) {
        // Constructor completo
        Empleado e1 = new Empleado(100, "Justo", "Programador", 80000);

        // Constructor reducido
        Empleado e2 = new Empleado("Lucas", "Nutricionista");
        Empleado e3 = new Empleado("Romina", "Odontologa");

        // Aumentos de salario
        e1.actualizarSalario(10);   // 10%
        e2.actualizarSalario(5000); // fijo

        // Mostrar info empleados
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);

        // Mostrar total
        System.out.println("Total empleados: " + Empleado.mostrarTotalEmpleados());
    }
}
