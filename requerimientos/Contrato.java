package requerimientos;

import java.util.ArrayList;

import java.util.Scanner;

public class Contrato {

    // atributos

    private int idContrato;

    private String nombrePersona;

    private String cedulaPersona;

    private String dependencia;

    private String cargo;

    private String codigo;

    private String grado;

    private String tipoDeVinculacion;

    private String fechaDeIngreso;

    private String asignacionMensual;

    private String tipoContrato;

    private double salario;

    // arraylist

    static ArrayList<Contrato> listaContratos = new ArrayList<>();

    // constructor

    public Contrato(

            int idContrato,

            String nombrePersona,

            String cedulaPersona,

            String dependencia,

            String cargo,

            String codigo,

            String grado,

            String tipoDeVinculacion,

            String fechaDeIngreso,

            String asignacionMensual,

            String tipoContrato,

            double salario

    ) {

        this.idContrato = idContrato;

        this.nombrePersona = nombrePersona;

        this.cedulaPersona = cedulaPersona;

        this.dependencia = dependencia;

        this.cargo = cargo;

        this.codigo = codigo;

        this.grado = grado;

        this.tipoDeVinculacion = tipoDeVinculacion;

        this.fechaDeIngreso = fechaDeIngreso;

        this.asignacionMensual = asignacionMensual;

        this.tipoContrato = tipoContrato;

        this.salario = salario;

    }

    // mostrar datos

    public void mostrarContrato() {

        System.out.println("id del contrato " + idContrato);

        System.out.println("nombre de la persona " + nombrePersona);

        System.out.println("cedula de la persona " + cedulaPersona);

        System.out.println("la dependencia de la persona es: " + dependencia);

        System.out.println("el cargo que tiene la persona es: " + cargo);

        System.out.println("el codigo del trabajador es :" + codigo);

        System.out.println("el grado de la persona es: " + grado);

        System.out.println("el tipo de vinculacion de la persona es: " + tipoDeVinculacion);

        System.out.println("la fecha de ingreso de la persona es " + fechaDeIngreso);

        System.out.println("la asignacion mensual de la persona es: " + asignacionMensual);

        System.out.println("tipo de contrato " + tipoContrato);

        System.out.println("salario de la persona " + salario);

    }

    // menu de contratos

    public static void menuContratos(Scanner sc) {

        int opcion;

        do {

            System.out.println("menu de contratos");

            System.out.println("1.crear contratos");

            System.out.println("2.ver contratos");

            System.out.println("3.ver todos los contratos");

            System.out.println("4.volver a inicio ");

            System.out.println("seleccione una opcion ");

            opcion = sc.nextInt();

            sc.nextLine();

            switch (opcion) {

                case 1:

                    crearContrato(sc);

                    break;

                case 2:

                    verContrato(sc);

                    break;

                case 3:

                    verTodos();

                    break;

                case 4:

                    System.out.println("volviendo");

                    break;

                default:

                    System.out.println("opcion invalida ");

                    break;

            }

        } while (opcion != 4);

    }

    // crear contrato

    public static void crearContrato(Scanner sc) {

        int idContrato = getIntByConsole(sc, "Ingrese id del contrato:");
        if (existeContrato(idContrato)) {

            System.out.println("Error: ya existe un contrato con ese ID");

            return;
        }

        String nombrePersona = getStringByConsole(sc, "ingrese el nombre de la persona");

        String cedulaPersona = getStringByConsole(sc, "ingrese la cedula de la persona ");

        String dependencia = getStringByConsole(sc, "ingrese la dependencia de la persona ");

        String cargo = getStringByConsole(sc, "ingrese el cargo de la persona ");

        String codigo = getStringByConsole(sc, "ingrese el codigo de la persona ");

        String grado = getStringByConsole(sc, "ingrese el grado la persona ");

        String tipoDeVinculacion = getStringByConsole(sc, "ingrese el tipo de vinculacion de la persona ");

        String feachaDeIngreso = getStringByConsole(sc, "ingrese la fecha de ingreso de la persona ");

        String asignacionMensual = getStringByConsole(sc, "ingrese la asignacion mensual de la persona");

        String tipoContrato = getStringByConsole(sc, "ingrese el tipo de contrato");

        double salario = getDoubleByConsole(sc, "ingrese el salario de la persona ");

        Contrato contrato = new Contrato(

                idContrato,

                nombrePersona,

                cedulaPersona,

                dependencia,

                cargo,

                codigo,

                grado,

                tipoDeVinculacion,

                feachaDeIngreso,

                asignacionMensual,

                tipoContrato,

                salario);

        listaContratos.add(contrato);

        System.out.println("contrato creado correctamente ");
    }

    // ver contrato

    public static void verContrato(Scanner sc) {

        System.out.println("ingrese id del contrato ");

        int idBuscar = sc.nextInt();

        boolean encontrado = false;

        for (Contrato contrato : listaContratos) {

            if (contrato.idContrato == idBuscar) {

                contrato.mostrarContrato();

                encontrado = true;

            }

        }

        if (!encontrado) {

            System.out.println("contrato no encontrado ");

        }

    }

    // ver todos

    public static void verTodos() {

        if (listaContratos.isEmpty()) {

            System.out.println("no hay contratos registrados");

        } else {

            for (Contrato ccontrato : listaContratos) {

                ccontrato.mostrarContrato();

            }

        }

    }

    // capturador de errores strings
    public static String getStringByConsole(Scanner sc, String mensaje) {
        while (true) {
            try {
                System.out.println(mensaje);
                return sc.nextLine();
            } catch (Exception e) {
                System.out.println("Error: el campo no puede estar vacio");
            }
        }
    }

    // capturador de errores double
    public static double getDoubleByConsole(Scanner sc, String mensaje) {

        double numero;

        while (true) {

            try {

                System.out.println(mensaje);

                numero = sc.nextDouble();

                sc.nextLine();

                return numero;

            } catch (Exception e) {

                System.out.println("Error: debe ingresar un numero entero");

                sc.nextLine();
            }
        }
    }

    // capturador de errores ints
    public static int getIntByConsole(Scanner sc, String mensaje) {

        int numero;

        while (true) {

            try {

                System.out.println(mensaje);

                numero = sc.nextInt();

                sc.nextLine();

                return numero;

            } catch (Exception e) {

                System.out.println("Error: debe ingresar un numero entero");

                sc.nextLine();
            }
        }
    }
    
    //validar que existe el contrato 
    public static boolean existeContrato(int idBuscar) {

        for (Contrato contrato : listaContratos) {

            if (contrato.idContrato == idBuscar) {

        return true;
            }
        }

        return false;
    }
}
