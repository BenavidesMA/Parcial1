/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package Vista;

import javax.swing.JOptionPane;
import Modelo.CalculoNotas;
import Modelo.Asignatura;
import Modelo.Definitivas;
import Modelo.EstudianteVirtual;
import Modelo.EstudiantePresencial;
import Modelo.ResultadoAprobacionVirtual;
import Modelo.ResultadoAprobacionPresencial;

/**
 *
 * @author Miguel
 */
public class MainClass {
    
    private static CalculoNotas[] notasvirtuales = new CalculoNotas[0];
    private static CalculoNotas[] notaspresenciales = new CalculoNotas[0];
    private static Definitivas[] definitivasvirtuales = new Definitivas[0];
    private static Definitivas[] definitivaspresenciales = new Definitivas[0];
    private static EstudianteVirtual[] virtual = new EstudianteVirtual[0];
    private static EstudiantePresencial[] presencial = new EstudiantePresencial[0];

    public static void main(String[] args) {
        System.out.println("Parcial POO");

        int opcion;

        do {
            opcion = Integer.parseInt(JOptionPane.showInputDialog(
                    "Menu\n"
                    + "1. Agregar Estudiantes \n"
                    + "2. Listar Estudiantes \n"
                    + "3. Salir\n"
                    + "\nElija una opcion"
            ));

            switch (opcion) {
                case 1:
                    agregarEstudiante();
                    break;
                case 2:
                    listarEstudiante();
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "Saliendo de la aplicacion");
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null, "Opcion invalida");
                    break;
            }

        } while (opcion != 3);
    }

    public static void agregarEstudiante() {

        
        String validacionvirtual = JOptionPane.showInputDialog("¿Hay estudiantes de modalidad virtual? (si/no) ");
        if("si".equals(validacionvirtual)){
            int numerovirtual = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de estudiantes virtuales"));
            int numeropresencial = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de estudiantes presenciales"));
            virtual = new EstudianteVirtual[numerovirtual];
            presencial = new EstudiantePresencial[numeropresencial];
            notasvirtuales = new CalculoNotas[numerovirtual];
            notaspresenciales = new CalculoNotas[numeropresencial];
            definitivasvirtuales = new Definitivas[numerovirtual];
            definitivaspresenciales = new Definitivas[numeropresencial];
            
        Asignatura nombres = new Asignatura("");
        for (int i = 0; i < virtual.length; i++) {
            while (true) {
                String nombre;
                int edad;
                int codigo;
                double notaMat;
                double notaDes;
                JOptionPane.showMessageDialog(null, "Creando estudiante de modalidad virtual...");
                nombre = JOptionPane.showInputDialog("Ingrese el nombre: ");
                edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la edad: "));
                codigo = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el codigo de estudiante: "));
                notaMat = Double.parseDouble(JOptionPane.showInputDialog(nombres.materiaMat()));
                notaDes = Double.parseDouble(JOptionPane.showInputDialog(nombres.materiaDes()));
                if (notaMat <= 5 && notaDes <= 5 && notaMat >= 0 && notaDes >= 0) {
                    if (codigo > 21000) {
                        virtual[i] = new EstudianteVirtual(nombre, edad, codigo);
                        notasvirtuales[i] = new CalculoNotas(notaDes, notaMat);
                        definitivasvirtuales[i] = new Definitivas(notasvirtuales[i].calcularDefinitva());
                        JOptionPane.showMessageDialog(null, "Ingreso exitoso");
                        break;
                    } else {
                        JOptionPane.showMessageDialog(null, "El codigo de estudiante debe ser mayor a 21000");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Ingrese notas mayores a 0 y menores que 5");
                }
            }}
        
        for (int i = 0; i < presencial.length; i++) {
            while (true) {
                String nombre;
                int edad;
                int codigo;
                double notaMat;
                double notaDes;
                JOptionPane.showMessageDialog(null, "Creando estudiante de modalidad presencial...");
                nombre = JOptionPane.showInputDialog("Ingrese el nombre: ");
                edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la edad: "));
                codigo = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el codigo de estudiante: "));
                notaMat = Double.parseDouble(JOptionPane.showInputDialog(nombres.materiaMat()));
                notaDes = Double.parseDouble(JOptionPane.showInputDialog(nombres.materiaDes()));
                if (notaMat <= 5 && notaDes <= 5 && notaMat >= 0 && notaDes >= 0) {
                    if (codigo > 21000) {
                        presencial[i] = new EstudiantePresencial(nombre, edad, codigo);
                        notaspresenciales[i] = new CalculoNotas(notaDes, notaMat);
                        definitivaspresenciales[i] = new Definitivas(notaspresenciales[i].calcularDefinitva());
                        JOptionPane.showMessageDialog(null, "Ingreso exitoso");
                        break;
                    } else {
                        JOptionPane.showMessageDialog(null, "El codigo de estudiante debe ser mayor a 21000");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Ingrese notas mayores a 0 y menores que 5");
                }
            }}
            
        }else{
       int numero = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de estudiantes"));
        presencial = new EstudiantePresencial[numero];
        notaspresenciales = new CalculoNotas[numero];
        definitivaspresenciales = new Definitivas[numero];
        Asignatura nombres = new Asignatura("");
        for (int i = 0; i < presencial.length; i++) {
            while (true) {
                String nombre;
                int edad;
                int codigo;
                double notaMat;
                double notaDes;
                JOptionPane.showMessageDialog(null, "Creando estudiante de modalidad presencial...");
                nombre = JOptionPane.showInputDialog("Ingrese el nombre: ");
                edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la edad: "));
                codigo = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el codigo de estudiante: "));
                notaMat = Double.parseDouble(JOptionPane.showInputDialog(nombres.materiaMat()));
                notaDes = Double.parseDouble(JOptionPane.showInputDialog(nombres.materiaDes()));
                if (notaMat <= 5 && notaDes <= 5 && notaMat >= 0 && notaDes >= 0) {
                    if (codigo > 21000) {
                        presencial[i] = new EstudiantePresencial(nombre, edad, codigo);
                        notaspresenciales[i] = new CalculoNotas(notaDes, notaMat);
                        definitivaspresenciales[i] = new Definitivas(notaspresenciales[i].calcularDefinitva());
                        JOptionPane.showMessageDialog(null, "Ingreso exitoso");
                        break;
                    } else {
                        JOptionPane.showMessageDialog(null, "El codigo de estudiante debe ser mayor a 21000");
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Ingrese notas mayores a 0 y menores que 5");
                }
            }
        }}
    }

    public static void listarEstudiante() {
        String lista = "Estudiantes registrados\n";
        ResultadoAprobacionVirtual resultadov = new ResultadoAprobacionVirtual();
        ResultadoAprobacionPresencial resultadop = new ResultadoAprobacionPresencial();
        if(virtual != null){
            lista += "Modalidad Virtual:\n";
        for (int i = 0; i < definitivasvirtuales.length; i++) {
            for (int j = i + 1; j < definitivasvirtuales.length; j++) {
                if (definitivasvirtuales[i].getDefinitivas() > definitivasvirtuales[j].getDefinitivas()) {
                    Definitivas tempDef = definitivasvirtuales[i];
                    definitivasvirtuales[i] = definitivasvirtuales[j];
                    definitivasvirtuales[j] = tempDef;
                    EstudianteVirtual tempEstv = virtual[i];
                    virtual[i] = virtual[j];
                    virtual[j] = tempEstv;

                }
            }
        }
        for (int i = 0; i < definitivaspresenciales.length; i++) {
            for (int j = i + 1; j < definitivaspresenciales.length; j++) {
                if (definitivaspresenciales[i].getDefinitivas() > definitivaspresenciales[j].getDefinitivas()) {
                    Definitivas tempDef = definitivaspresenciales[i];
                    definitivaspresenciales[i] = definitivaspresenciales[j];
                    definitivaspresenciales[j] = tempDef;
                    EstudiantePresencial tempEstp = presencial[i];
                    presencial[i] = presencial[j];
                    presencial[j] = tempEstp;

                }
            }
        }
        
        for (int i = 0; i < virtual.length && i < notasvirtuales.length; i++) {
            if (virtual[i] != null && notasvirtuales[i] != null) {
                double definitiva = definitivasvirtuales[i].getDefinitivas();
                if (definitiva >= 3.5) {
                    lista +=(i + 1) + " - Nombre: " + virtual[i].getNombre()
                            + ", Edad: " + virtual[i].getEdad()
                            + ", Codigo: " + virtual[i].getCodigo()
                            + ", Definitiva: " + definitiva + resultadov.positivoAprobacion() + "\n";
                } else {
                    lista += (i + 1) + " - Nombre: " + virtual[i].getNombre()
                            + ", Edad: " + virtual[i].getEdad()
                            + ", Codigo: " + virtual[i].getCodigo()
                            + ", Definitiva: " + definitiva + resultadov.negativoAprobacion() + "\n";
                }
            }
        }
        
        lista += "Modalidad Presencial:\n";
        for (int i = 0; i < presencial.length && i < notaspresenciales.length; i++) {
            if (presencial[i] != null && notaspresenciales[i] != null) {
                double definitiva = definitivaspresenciales[i].getDefinitivas();
                if (definitiva >= 3.5) {
                    lista +=(i + 1) + " - Nombre: " + presencial[i].getNombre()
                            + ", Edad: " + presencial[i].getEdad()
                            + ", Codigo: " + presencial[i].getCodigo()
                            + ", Definitiva: " + definitiva + resultadop.positivoAprobacion() + "\n";
                } else {
                    lista += (i + 1) + " - Nombre: " + presencial[i].getNombre()
                            + ", Edad: " + presencial[i].getEdad()
                            + ", Codigo: " + presencial[i].getCodigo()
                            + ", Definitiva: " + definitiva + resultadop.negativoAprobacion() + "\n";
                }
            }
        }
        JOptionPane.showMessageDialog(null, lista);
        
        }else{
        for (int i = 0; i < definitivaspresenciales.length; i++) {
            for (int j = i + 1; j < definitivaspresenciales.length; j++) {
                if (definitivaspresenciales[i].getDefinitivas() > definitivaspresenciales[j].getDefinitivas()) {
                    Definitivas tempDef = definitivaspresenciales[i];
                    definitivaspresenciales[i] = definitivaspresenciales[j];
                    definitivaspresenciales[j] = tempDef;
                    EstudiantePresencial tempEst = presencial[i];
                    presencial[i] = presencial[j];
                    presencial[j] = tempEst;

                }
            }
        }

        for (int i = 0; i < presencial.length && i < notaspresenciales.length; i++) {
            if (presencial[i] != null && notaspresenciales[i] != null) {
                double definitiva = definitivaspresenciales[i].getDefinitivas();
                if (definitiva >= 3.5) {
                    lista += (i + 1) + " - Nombre: " + presencial[i].getNombre()
                            + ", Edad: " + presencial[i].getEdad()
                            + ", Codigo: " + presencial[i].getCodigo()
                            + ", Definitiva: " + definitiva + resultadop.positivoAprobacion() + "\n";
                } else {
                    lista += (i + 1) + " - Nombre: " + presencial[i].getNombre()
                            + ", Edad: " + presencial[i].getEdad()
                            + ", Codigo: " + presencial[i].getCodigo()
                            + ", Definitiva: " + definitiva + resultadop.negativoAprobacion() + "\n";
                }
            }
        }

        JOptionPane.showMessageDialog(null, lista);
    }}

}
