package requerimientos;

import java.util.ArrayList;

import java.util.Scanner;

public class Persona {

    // ATRIBUTOS

    private String name;

    private int document_id;

    private String email;

    private String localDate;

    private int age;

    private String gender;

    private String state;

    private String rh;

    private String phone;

    private boolean active;

    // ARRAYLIST

    static ArrayList<Persona> listaPersonas = new ArrayList<>();

    // CONSTRUCTOR

    public Persona(

            String nombre,

            int cedula,

            String email,

            String fechadeNacimmiento,

            int edad,

            String genero,

            String estado,

            String rh,

            String telefono,

            boolean activo) {

        this.name = nombre;

        this.document_id = cedula;

        this.email = email;

        this.localDate = fechadeNacimmiento;

        this.age = edad;

        this.gender = genero;

        this.state = estado;

        this.rh = rh;

        this.phone = telefono;

        this.active = activo;

    }

    // geters

    public int getCedula() {

        return document_id;

    }

    public boolean isActivo() {

        return active;

    }

    // mostrar datos

    public void mostrarDatos() {

        System.out.println("datos");

        System.out.println("nombre: " + name);

        System.out.println("cedula: " + document_id);

        System.out.println("email: " + email);

        System.out.println("fecha: " + localDate);

        System.out.println("edad: " + age);

        System.out.println("genero: " + gender);

        System.out.println("estado: " + state);

        System.out.println("rh: " + rh);

        System.out.println("telefono: " + phone);

        System.out.println("activo: " + active);

    }

    // METODO MENU

    public static void menuPersonas() {

        Scanner sc = new Scanner(System.in);

        int opcion;

        do {

            System.out.println("MENU DE PERSONAS ");

            System.out.println("1.crear personas ");

            System.out.println("2.buscar personas por cedula");

            System.out.println("3.mostrar todas las personas ");

            System.out.println("4.mostrar personas activas");

            System.out.println("5.mostrar personas inactivas");

            System.out.println("6.volver al menu principal ");

            System.out.println("seleccione una opcion ");

            opcion = sc.nextInt();

            sc.nextLine();

            switch (opcion) {

                case 1:

                    crearPersona(sc);

                    break;

                case 2:

                    buscarPersona(sc);

                    break;

                case 3:

                    mostrarTodas();

                    break;

                case 4:

                    mostrarActivas();

                    break;

                case 5:

                    mostrarInactivas();

                    break;

                case 6:

                    System.out.println("volviendo al menu principal");

                    break;

                default:

                    System.out.println("opcion invalida");

            }

        } while (opcion != 6);

    }

    // crear personas

    public static void crearPersona(Scanner sc) {

        String name = getStringByConsole(sc, "ingrese nombre ");

        int document_id = getIntByConsole(sc, "ingrese la cedula");

        String email = getEmailValido(sc, "ingrese su email");

        String localDate = getStringByConsole(sc, "ingrese la fecha de nacimiento");

        int age = getIntByConsole(sc, "ingrese la edad");

        String gender = getStringByConsole(sc, "ingrese el genero ");

        String state = getStringByConsole(sc, "ingrese el estado");

        String rh = getStringByConsole(sc, "ingrese el tipo de sangre");

        String phone = getStringByConsole(sc, "ingrese el telefono ");

        boolean active = false;

        boolean valido = false;

        while (!valido) {

            try {

                System.out.println("la persona esta activa: true o false");

                active = sc.nextBoolean();

                valido = true;

            } catch (Exception e) {

                System.out.println("dato invalido, ingrese true o false");

                sc.nextLine();

            }

        }

        sc.nextLine();

        Persona personas = new Persona(

                name,

                document_id,

                email,

                localDate,

                age,

                gender,

                state,

                rh,

                phone,

                active

        );

        listaPersonas.add(personas);

        System.out.println("persona registrada correctamente ");

    }

    // buscar persona

    public static void buscarPersona(Scanner sc) {

        System.out.println("ingresa la cedula de la persona ");

        int buscarCedula = sc.nextInt();

        sc.nextLine();

        boolean encontrada = false;

        for (Persona personas : listaPersonas) {

            if

            (personas.getCedula() == buscarCedula) {

                personas.mostrarDatos();

                encontrada = true;

            }

        }

        if (!encontrada) {

            System.out.println("persona no enocntrada");

        }

    }

    // mostrar all persons

    public static void mostrarTodas() {

        if (listaPersonas.isEmpty()) {

            System.out.println("no hay personas registradas ");

        } else {

            for (Persona personas : listaPersonas) {

                personas.mostrarDatos();

            }

        }

    }

    // mostrar actives persons

    public static void mostrarActivas() {

        for (Persona personas : listaPersonas) {

            if (personas.isActivo()) {

                personas.mostrarDatos();

            }

        }

    }

    // mostrar inactive persons

    public static void mostrarInactivas() {

        for (Persona personas : listaPersonas) {

            if (!personas.isActivo()) {

                personas.mostrarDatos();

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

    //validar email
    public static String getEmailValido(Scanner sc, String mensaje) {

    String email;

    while (true) {

        try {

            System.out.println(mensaje);

            email = sc.nextLine();

            if (email.matches("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")){

                return email;

            } else {

                System.out.println("Error: correo invalido");

            }

        } catch (Exception e) {

            System.out.println("Error al ingresar el correo");
        }
    }
}
}
