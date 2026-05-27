package requerimientos;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        int opcion;

        do {
       
            System.out.println("MENU PRINCIPAL");
       
            System.out.println("1.operacion de personas");
       
            System.out.println("2.operacion de contratos");

            System.out.println("3.control de vacaciones");

            System.out.println("4.manejo de situaciones administrativas");
            
            System.out.println("5.control de bienestar e incentivos ");
            
            System.out.println("6.seguridad y salud de trabajadores");
       
            System.out.println("7.salir");
       
            System.out.println("selecciona una opcion");
            
            opcion = sc.nextInt();

            switch (opcion) {
       
                case 1:
       
                    Persona.menuPersonas();
        
                    break;
                
                case 2:
                    
                    Contrato.menuContratos(sc);
                    
                    break;

                case 3:
                    
                    SituacionAdministrativa.menuSituaciones();
                    
                    break;
                case 4:
                    
                    Vacaciones.menuVacaciones();
                    
                    break;
                case 5:

                    BienestareIncentivos.menuBienestar();

                    break;

                case 6:

                    SeguridadySalud.menuSeguridadSalud();
                    break;
                case 7:
                    
                    System.out.println("saliendo del sistema ");
                    
                    break;
            
                default:
                    
                    System.out.println("opcion invalida ");
                    
                    break;
            
            }
        
        } while (opcion !=3);
    
        sc.close();

    }

}

