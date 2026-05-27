package requerimientos;

import java.util.ArrayList;
import java.util.Scanner;

public class Vacaciones {

    static Scanner entrada = new Scanner(System.in);

    //lista de vacaciones
    static ArrayList<String> listaVacaciones = new ArrayList<>();

    //menu de vacaciones
    public static void menuVacaciones() {

        int opcion;

        do {

            System.out.println("CONTROL DE VACACIONES");

            System.out.println("1. registrar vacaciones");

            System.out.println("2. mostrar vacaciones por cedula");

            System.out.println("3. mostrar todas las vacaciones");

            System.out.println("4. alerta de vacaciones pendientes");

            System.out.println("5. servidores que deben salir a vacaciones");

            System.out.println("6. volver");

            opcion = getIntByConsole(
                    entrada,
                    "seleccione una opcion"
            );

            switch (opcion) {

                case 1:

                    registrarVacaciones();

                    break;

                case 2:

                    mostrarVacacionesPorCedula();

                    break;

                case 3:

                    mostrarTodasVacaciones();

                    break;

                case 4:

                    alertaVacacionesPendientes();

                    break;

                case 5:

                    servidoresVacacionesActuales();

                    break;

                case 6:

                    System.out.println("volviendo...");

                    break;

                default:

                    System.out.println("opcion invalida");

            }

        } while (opcion != 6);

    }

    //registrar vacacioens
    public static void registrarVacaciones() {

        String cedula;

        String fechaInicio;

        String fechaFin;

        String periodo;

        String actoAdministrativo;

        int periodosPendientes;

        cedula = getStringByConsole(
                entrada,
                "ingrese la cedula"
        );

        fechaInicio = getStringByConsole(
                entrada,
                "ingrese fecha inicio"
        );

        fechaFin = getStringByConsole(
                entrada,
                "ingrese fecha fin"
        );

        periodo = getStringByConsole(
                entrada,
                "ingrese periodo cubierto"
        );

        actoAdministrativo = getStringByConsole(
                entrada,
                "ingrese acto administrativo"
        );

        periodosPendientes = getIntByConsole(
                entrada,
                "ingrese cantidad de periodos pendientes"
        );

        listaVacaciones.add(

                "cedula:" + cedula
                + " fecha inicio:" + fechaInicio
                + " fecha fin:" + fechaFin
                + " periodo:" + periodo
                + " acto administrativo:" + actoAdministrativo
                + " periodos pendientes:" + periodosPendientes
        );

        System.out.println("vacaciones registradas correctamente");

    }

    //MOSTRAR POR CEDULA
    public static void mostrarVacacionesPorCedula() {

        String cedula;

        boolean encontrada = false;

        cedula = getStringByConsole(
                entrada,
                "ingrese la cedula"
        );

        for (String v : listaVacaciones) {

            if (v.contains("cedula:" + cedula)) {

                System.out.println(v);

                encontrada = true;

            }

        }

        if (!encontrada) {

            System.out.println("no existen vacaciones registradas");

        }

    }

    //MOSTRAR TODAS
    public static void mostrarTodasVacaciones() {

        if (listaVacaciones.isEmpty()) {

            System.out.println("no hay vacaciones registradas");

        } else {

            for (String v : listaVacaciones) {

                System.out.println(v);

            }

        }

    }

    //ALERTA DE PERIODOS PENDIENTES
    public static void alertaVacacionesPendientes() {

        boolean alerta = false;

        for (String v : listaVacaciones) {

            if (v.contains("periodos pendientes:2")
                    || v.contains("periodos pendientes:3")
                    || v.contains("periodos pendientes:4")
                    || v.contains("periodos pendientes:5")) {

                System.out.println(
                        "ALERTA: servidor con mas de un periodo pendiente"
                );

                System.out.println(v);

                alerta = true;

            }

        }

        if (!alerta) {

            System.out.println(
                    "no existen servidores con vacaciones pendientes"
            );

        }

    }

    //SERVIDORES QUE DEBEN SALIR A VACACIONES
    public static void servidoresVacacionesActuales() {

        boolean encontrados = false;

        System.out.println(
                "SERVIDORES QUE DEBEN SALIR A VACACIONES"
        );

        for (String v : listaVacaciones) {

            if (v.contains("periodos pendientes:1")
                    || v.contains("periodos pendientes:2")
                    || v.contains("periodos pendientes:3")
                    || v.contains("periodos pendientes:4")) {

                System.out.println(v);

                encontrados = true;

            }

        }

        if (!encontrados) {

            System.out.println(
                    "no existen servidores pendientes"
            );

        }

    }

    //CAPTURA STRING
    public static String getStringByConsole(
            Scanner sc,
            String mensaje
    ) {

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

                System.out.println(
                        "error: el campo no puede estar vacio"
                );

            }

        }

    }

    //CAPTURA INT
    public static int getIntByConsole(
            Scanner sc,
            String mensaje
    ) {

        int numero;

        while (true) {

            try {

                System.out.println(mensaje);

                numero = sc.nextInt();

                sc.nextLine();

                return numero;

            } catch (Exception e) {

                System.out.println(
                        "error: debe ingresar un numero"
                );

                sc.nextLine();

            }

        }

    }

}