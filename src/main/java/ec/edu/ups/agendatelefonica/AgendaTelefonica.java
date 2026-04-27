/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ec.edu.ups.agendatelefonica;
import ec.edu.ups.agendatelefonica.telefono.OperadoraTelefonica;
import ec.edu.ups.agendatelefonica.telefono.Persona;
import ec.edu.ups.agendatelefonica.telefono.Telefono;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;


/**
 *
 * @author katherine
 */
public class AgendaTelefonica {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        ArrayList<Persona> personas =new ArrayList<>();
        ArrayList<OperadoraTelefonica> operadoras = new ArrayList<>();
        
        int opcion;
        
        do{
            
            System.out.println("///// BIENVENIDOS AL MENU /////");
            System.out.println("1. Registrar contactos. ");
            System.out.println("2. Registrar Operadoras. ");
            System.out.println("3. Registrar telefonos. ");
            System.out.println("4. Salir. ");
            System.out.print("Ingrese la opcion: ");
            
            opcion = sc.nextInt();
            sc.nextLine();
            
            switch(opcion){
                case 1: 
                    String continuar;
                    do{
                        System.out.println("/// Bienvenido al registro de contactos ///");
                        System.out.print("Ingrese el numero de cedula: ");
                        String cedula = sc.nextLine();
                        System.out.print("Ingrese el nombre: ");
                        String nombre = sc.nextLine();
                        System.out.print("Ingrese el añO de nacimiento: ");
                        int anio = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Ingrese el mes de nacimiento: ");
                        int mes = sc.nextInt();
                        System.out.print("Ingrese el dia de nacimiento: ");
                        int dia = sc.nextInt();
                        sc.nextLine();
        
                        Date fechaNacimiento = new Date(anio - 1900, mes - 1, dia);
                        Persona persona = new Persona(cedula, nombre, fechaNacimiento);
                        personas.add(persona);
                        System.out.println("Persona registrada correctamente.");
                        System.out.println("¿Registrar otra persona?(S/N): ");
                        continuar = sc.nextLine();
                    }while(continuar.equalsIgnoreCase("S"));
                    System.out.println("Saliendo...");break;
                case 2:
                    String continuar1;
                    do{
                        System.out.print("Ingrese el codigo de la operadora: ");
                        int codigo = sc.nextInt();
                        sc.nextLine();
                        System.out.print("Ingrese el nombre de la operadora: ");
                        String nombreOperadora = sc.nextLine();
        
                        OperadoraTelefonica operadora =new OperadoraTelefonica(codigo, nombreOperadora);
                        operadoras.add(operadora);
                        System.out.println("Operadora registrada correctamente.");
                        System.out.println("¿Continuar agregando operadoras?(S/N): ");
                        continuar1= sc.nextLine();
                    }while (continuar1.equalsIgnoreCase("S"));
                    System.out.println("Saliendo...");break;
                case 3:
                    System.out.println("En construccion, ingrese otro valor...");
                    break;
                default:
                    System.out.println("Entrada invalida, intente otra vez...");
                    break;
            }
        }while(opcion!=4);
        System.out.println("----Programa Finalizado----");
    }
        
}

   
       

