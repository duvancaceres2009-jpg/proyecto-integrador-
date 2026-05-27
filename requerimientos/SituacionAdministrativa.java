package requerimientos;

import java.util.ArrayList;

import java.util.Scanner;

public class SituacionAdministrativa {

    static Scanner entrada = new Scanner(System.in);

    // listas
    static ArrayList<String> situaciones = new ArrayList<>();

    // menu de situaciones
    public static void menuSituaciones() {

        int opcion = 0;

        boolean valido = false;

        do {

            System.out.println("situaciones administrativas");

            System.out.println("1.registrar situacion");

            System.out.println("2.mostrar situaciones ");

            System.out.println("3.volver");

            while (!valido) {

                try {

                    opcion = entrada.nextInt();

                    entrada.nextInt();

                    valido = true;

                } catch (Exception e) {

                    System.out.println("dato invalido, digite un numero");

                    entrada.nextLine();

                }

            }

            valido = false;

            switch (opcion) {

                case 1:

                    registrarSituacion();

                    break;

                case 2:

                    mostrarSituaciones();

                    break;

                case 3:

                    System.out.println("volviendo...");

                    break;

                default:

                    System.out.println("opcion invalida");

            }

        } while (opcion != 3);

    }

    // registrar situacion
    public static void registrarSituacion() {

        entrada.nextLine();

        String cedula;

        String tipo = "";

        String fecha;

        boolean repetida = false;

        cedula = getStringByConsole(
                entrada,
                "numero de cedula");

        // valida si ya hay situacioens
        for (String s : situaciones) {

            if (s.contains("cedula:" + cedula)
                    && s.contains("estado:ACTIVA")) {

                repetida = true;

            }

        }

        if (repetida) {

            System.out.println(
                    "error: la persona ya tiene una situacion administrativa activa");

            return;
        }

        System.out.println("TIPOS DE SITUACIONES");

        System.out.println("1. permisos");

        System.out.println("2. licencias");

        System.out.println("3. encargos");

        System.out.println("4. traslados");

        System.out.println("5. comisiones");

        int opcion = getIntByConsole(
                entrada,
                "seleccione una opcion");

        switch (opcion) {

            case 1:

                System.out.println("TIPOS DE PERMISOS");

                System.out.println("1. permiso 1 dia");

                System.out.println("2. permiso 2 dias");

                System.out.println("3. permiso 3 dias");

                int permiso = getIntByConsole(
                        entrada,
                        "seleccione el permiso");

                switch (permiso) {

                    case 1:

                        tipo = "permiso de 1 dia";

                        break;

                    case 2:

                        tipo = "permiso de 2 dias";

                        break;

                    case 3:

                        tipo = "permiso de 3 dias";

                        break;

                    default:

                        System.out.println("permiso invalido");

                        return;

                }

                break;

            case 2:

                System.out.println("TIPOS DE LICENCIAS");

                System.out.println("1. remunerada");

                System.out.println("2. no remunerada");

                System.out.println("3. maternidad");

                System.out.println("4. paternidad");

                System.out.println("5. enfermedad");

                int licencia = getIntByConsole(
                        entrada,
                        "seleccione la licencia");

                switch (licencia) {

                    case 1:

                        tipo = "licencia remunerada";

                        break;

                    case 2:

                        tipo = "licencia no remunerada";

                        break;

                    case 3:

                        tipo = "licencia por maternidad";

                        break;

                    case 4:

                        tipo = "licencia por paternidad";

                        break;

                    case 5:

                        tipo = "licencia por enfermedad";

                        break;

                    default:

                        System.out.println("licencia invalida");

                        return;

                }

                break;

            case 3:

                tipo = "encargo";

                break;

            case 4:

                tipo = "traslado";

                break;

            case 5:

                tipo = "comision";

                break;

            default:

                System.out.println("opcion invalida");

                return;

        }

        fecha = getStringByConsole(
                entrada,
                "ingrese la fecha");

        situaciones.add(

                "cedula:" + cedula
                        + " | tipo:" + tipo
                        + " | fecha:" + fecha
                        + " | estado:ACTIVA");

        System.out.println(
                "situacion administrativa registrada correctamente");

    }

    // mostarr situaciones
    public static void mostrarSituaciones() {

        System.out.println("lista de situaciones");

        if (situaciones.isEmpty()) {

            System.out.println("no hay situaciones registradas");

        } else {

            for (String s : situaciones) {

                System.out.println(s);

            }

        }

    }

    // capturador de errores strings
    public static String getStringByConsole(Scanner sc, String mensaje) {

        String dato;

        while (true) {

            try {

                System.out.println(mensaje);

                dato = sc.nextLine();

                if (dato.isEmpty()) {

                    throw new Exception();
                }

                return dato;

            } catch (Exception e) {

                System.out.println("Error: el campo no puede estar vacio");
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

}
