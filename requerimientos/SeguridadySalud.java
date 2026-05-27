package requerimientos;

import java.util.ArrayList;
import java.util.Scanner;

public class SeguridadySalud {

    static Scanner entrada = new Scanner(System.in);

    //LISTAS
    static ArrayList<String> perfiles = new ArrayList<>();

    static ArrayList<String> evaluaciones = new ArrayList<>();

    static ArrayList<String> accidentes = new ArrayList<>();

    //MENU
    public static void menuSeguridadSalud() {

        int opcion;

        do {

            System.out.println("SEGURIDAD Y SALUD EN EL TRABAJO");

            System.out.println("1. registrar perfil sociodemografico");

            System.out.println("2. registrar evaluacion medica");

            System.out.println("3. consultar condiciones medicas");

            System.out.println("4. registrar accidente o incidente");

            System.out.println("5. mostrar accidentes e incidentes");

            System.out.println("6. volver");

            opcion = getIntByConsole(
                    entrada,
                    "seleccione una opcion"
            );

            switch (opcion) {

                case 1:

                    registrarPerfil();

                    break;

                case 2:

                    registrarEvaluacion();

                    break;

                case 3:

                    consultarCondiciones();

                    break;

                case 4:

                    registrarAccidente();

                    break;

                case 5:

                    mostrarAccidentes();

                    break;

                case 6:

                    System.out.println("volviendo...");

                    break;

                default:

                    System.out.println("opcion invalida");

            }

        } while (opcion != 6);

    }

    //REGISTRAR PERFIL
    public static void registrarPerfil() {

        String cedula;

        String edad;

        String sexo;

        String estadoCivil;

        String escolaridad;

        String vivienda;

        String personasCargo;

        String ocupacion;

        String areaTrabajo;

        String turno;

        cedula = getStringByConsole(
                entrada,
                "ingrese cedula"
        );

        edad = getStringByConsole(
                entrada,
                "ingrese edad"
        );

        sexo = getStringByConsole(
                entrada,
                "ingrese sexo"
        );

        estadoCivil = getStringByConsole(
                entrada,
                "ingrese estado civil"
        );

        escolaridad = getStringByConsole(
                entrada,
                "ingrese nivel de escolaridad"
        );

        vivienda = getStringByConsole(
                entrada,
                "ingrese tipo de vivienda"
        );

        personasCargo = getStringByConsole(
                entrada,
                "ingrese personas a cargo"
        );

        ocupacion = getStringByConsole(
                entrada,
                "ingrese ocupacion"
        );

        areaTrabajo = getStringByConsole(
                entrada,
                "ingrese area de trabajo"
        );

        turno = getStringByConsole(
                entrada,
                "ingrese turno"
        );

        perfiles.add(

                "cedula:" + cedula
                + " | edad:" + edad
                + " | sexo:" + sexo
                + " | estado civil:" + estadoCivil
                + " | escolaridad:" + escolaridad
                + " | vivienda:" + vivienda
                + " | personas a cargo:" + personasCargo
                + " | ocupacion:" + ocupacion
                + " | area:" + areaTrabajo
                + " | turno:" + turno
        );

        System.out.println(
                "perfil registrado correctamente"
        );

    }

    //REGISTRAR EVALUACION MEDICA
    public static void registrarEvaluacion() {

        String cedula;

        String concepto = "";

        cedula = getStringByConsole(
                entrada,
                "ingrese cedula"
        );

        System.out.println("CONCEPTO MEDICO");

        System.out.println("1. apto");

        System.out.println("2. apto con restricciones");

        System.out.println("3. no apto");

        int opcion = getIntByConsole(
                entrada,
                "seleccione una opcion"
        );

        switch (opcion) {

            case 1:

                concepto = "apto";

                break;

            case 2:

                concepto = "apto con restricciones";

                break;

            case 3:

                concepto = "no apto";

                break;

            default:

                System.out.println("opcion invalida");

                return;

        }

        evaluaciones.add(

                "cedula:" + cedula
                + " | concepto:" + concepto
        );

        System.out.println(
                "evaluacion registrada correctamente"
        );

    }

    //CONSULTAR CONDICIONES MEDICAS
    public static void consultarCondiciones() {

        String usuario;

        String contraseña;

        boolean encontrado = false;

        usuario = getStringByConsole(
                entrada,
                "ingrese usuario directivo"
        );

        contraseña = getStringByConsole(
                entrada,
                "ingrese contraseña"
        );

        //ACCESO AUTORIZADO
        if (
                usuario.equals("admin")
                && contraseña.equals("123")
        ) {

            String cedula;

            cedula = getStringByConsole(
                    entrada,
                    "ingrese cedula"
            );

            for (String e : evaluaciones) {

                if (e.contains("cedula:" + cedula)) {

                    System.out.println(e);

                    encontrado = true;

                }

            }

            if (!encontrado) {

                System.out.println(
                        "no existen evaluaciones registradas"
                );

            }

        } else {

            System.out.println(
                    "acceso denegado"
            );

        }

    }

    //REGISTRAR ACCIDENTE O INCIDENTE
    public static void registrarAccidente() {

        String cedula;

        String tipo;

        String descripcion;

        String fecha;

        cedula = getStringByConsole(
                entrada,
                "ingrese cedula"
        );

        System.out.println("TIPO DE EVENTO");

        System.out.println("1. accidente");

        System.out.println("2. incidente");

        int opcion = getIntByConsole(
                entrada,
                "seleccione una opcion"
        );

        switch (opcion) {

            case 1:

                tipo = "accidente";

                break;

            case 2:

                tipo = "incidente";

                break;

            default:

                System.out.println("opcion invalida");

                return;

        }

        descripcion = getStringByConsole(
                entrada,
                "ingrese descripcion"
        );

        fecha = getStringByConsole(
                entrada,
                "ingrese fecha"
        );

        accidentes.add(

                "cedula:" + cedula
                + " | tipo:" + tipo
                + " | descripcion:" + descripcion
                + " | fecha:" + fecha
        );

        System.out.println(
                "evento registrado correctamente"
        );

    }

    //MOSTRAR ACCIDENTES
    public static void mostrarAccidentes() {

        if (accidentes.isEmpty()) {

            System.out.println(
                    "no existen accidentes o incidentes"
            );

        } else {

            for (String a : accidentes) {

                System.out.println(a);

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