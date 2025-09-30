
package pckg.connection;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        EmpleadoDAO dao = new EmpleadoDAO();

        
        dao.insertarEmpleado("Ana Lopez", "Ventas");
        dao.insertarEmpleado("Carlos Perez", "TI");
        dao.insertarEmpleado("Marea Garcia", "RRHH");

        
        List<Empleado> empleados = dao.listarEmpleados();
        System.out.println("Empleados registrados:");
        for (Empleado e : empleados) {
            System.out.println(e);
        }
    }
}
