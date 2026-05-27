package requerimientos;

import java.util.ArrayList;
import java.util.Scanner;

public class BienestareIncentivos {

    static Scanner entrada = new Scanner(System.in);

    //LISTA DE BENEFICIOS
    static ArrayList<String> beneficios = new ArrayList<>();

    //MENU
    public static void menuBienestar() {

        int opcion;

        do {

            System.out.println("BIENESTAR E INCENTIVOS");

            System.out.println("1. registrar beneficio");

            System.out.println("2. mostrar beneficios por cedula");

            System.out.println("3. mostrar todos los beneficios");

            System.out.println("4. volver");

            opcion = getIntByConsole(
                    entrada,
                    "seleccione una opcion"
            );

            switch (opcion) {

                case 1:

                    registrarBeneficio();

                    break;

                case 2:

                    mostrarBeneficiosCedula();

                    break;

                case 3:

                    mostrarTodosBeneficios();

                    break;

                case 4:

                    System.out.println("volviendo...");

                    break;

                default:

                    System.out.println("opcion invalida");

            }

        } while (opcion != 4);

    }

    //REGISTRAR BENEFICIO
    public static void registrarBeneficio() {

        String cedula;

        String tipoBeneficio = "";

        String fecha;

        boolean repetido = false;

        cedula = getStringByConsole(
                entrada,
                "ingrese la cedula"
        );

        System.out.println("TIPOS DE BENEFICIOS");

        System.out.println("1. cumpleaños celebra la vida");

        System.out.println("2. tiempo de servicio");

        System.out.println("3. reconocimientos");

        System.out.println("4. capacitaciones");

        int opcion = getIntByConsole(
                entrada,
                "seleccione una opcion"
        );

        switch (opcion) {

            case 1:

                tipoBeneficio = "cumpleaños";

                break;

            case 2:

                tipoBeneficio = "tiempo de servicio";

                break;

            case 3:

                tipoBeneficio = "reconocimientos";

                break;

            case 4:

                tipoBeneficio = "capacitaciones";

                break;

            default:

                System.out.println("opcion invalida");

                return;

        }

        fecha = getStringByConsole(
                entrada,
                "ingrese periodo o fecha ejemplo: 2026"
        );

        //VALIDACIONES
        for (String b : beneficios) {

            //CUMPLEAÑOS Y TIEMPO DE SERVICIO
            if (
                    (tipoBeneficio.equals("cumpleaños")
                    || tipoBeneficio.equals("tiempo de servicio"))
                    &&
                    b.contains("cedula:" + cedula)
                    &&
                    b.contains("tipo:" + tipoBeneficio)
                    &&
                    b.contains("fecha:" + fecha)
            ) {

                repetido = true;

            }

            //RECONOCIMIENTOS
            if (
                    tipoBeneficio.equals("reconocimientos")
                    &&
                    b.contains("cedula:" + cedula)
                    &&
                    b.contains("tipo:reconocimientos")
                    &&
                    b.contains("fecha:" + fecha)
            ) {

                repetido = true;

            }

            //CAPACITACIONES
            if (
                    tipoBeneficio.equals("capacitaciones")
                    &&
                    b.contains("cedula:" + cedula)
                    &&
                    b.contains("tipo:capacitaciones")
                    &&
                    b.contains("fecha:" + fecha)
            ) {

                repetido = true;

            }

        }

        if (repetido) {

            System.out.println(
                    "error: este beneficio ya fue solicitado en este periodo"
            );

        } else {

            beneficios.add(

                    "cedula:" + cedula
                    + " | tipo:" + tipoBeneficio
                    + " | fecha:" + fecha
            );

            System.out.println(
                    "beneficio registrado correctamente"
            );

        }

    }

    //MOSTRAR POR CEDULA
    public static void mostrarBeneficiosCedula() {

        String cedula;

        boolean encontrado = false;

        cedula = getStringByConsole(
                entrada,
                "ingrese la cedula"
        );

        for (String b : beneficios) {

            if (b.contains("cedula:" + cedula)) {

                System.out.println(b);

                encontrado = true;

            }

        }

        if (!encontrado) {

            System.out.println(
                    "no existen beneficios registrados"
            );

        }

    }

    //MOSTRAR TODOS
    public static void mostrarTodosBeneficios() {

        if (beneficios.isEmpty()) {

            System.out.println(
                    "no hay beneficios registrados"
            );

        } else {

            for (String b : beneficios) {

                System.out.println(b);

            }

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