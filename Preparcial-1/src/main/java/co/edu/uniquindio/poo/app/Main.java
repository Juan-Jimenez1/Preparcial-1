package co.edu.uniquindio.poo.app;

import co.edu.uniquindio.poo.model.Database;
import co.edu.uniquindio.poo.model.Mascota;
import co.edu.uniquindio.poo.model.Veterinario;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        menuPrincipal();
    }

    public static void mostrarMascotas(List<Mascota>mascotas) {
        for(Mascota mascota:mascotas){
            System.out.println(mascota);
        }
    }


    public static void mostrarLosSchnauzer(List<Mascota>mascotas){
        for(Mascota mascota:mascotas){
            if(mascota.getRace().equalsIgnoreCase("Schnauzer")){
                System.out.println(mascota);
            }
        }
    }

    public static void contarLosPinscher(List<Mascota>mascotas){
        int contador=0;
        for(Mascota mascota:mascotas){
            if(mascota.getRace().equalsIgnoreCase("pinscher")){
                contador++;
            }
        }
        System.out.println("El numero de Pinschers es: "+contador);
    }
    public static void mostrarVeterinarios(List<Veterinario>veterinarios) {
        for(Veterinario veterinario:veterinarios){
            System.out.println(veterinario);
        }
    }

    public static void agregarMascota(Mascota mascota) {
        if(Database.getInstance().mascotas.contains(mascota)){
            System.out.println("La mascota ya existe");
        }else{
            Database.getInstance().mascotas.add(mascota);
            System.out.println("La mascota se agrego correctamente");
        }
    }


    public static void agregarVeterinario(Veterinario veterinario) {
        for(Veterinario veterinario1:Database.getInstance().veterinarios){
            if(veterinario1.getName().equalsIgnoreCase(veterinario.getName())){
               System.out.println("El veterinario ya existe");
               return;
            }
        }
        Database.getInstance().veterinarios.add(veterinario);
        System.out.println("El veterinario se agrego correctamente");
    }

    public static void actualizarVeterinario(String nombre, Veterinario veterinario) {
       for(Veterinario veterinario1:Database.getInstance().veterinarios){
           if(veterinario1.getName().equalsIgnoreCase(nombre)){
               Database.getInstance().veterinarios.set(Database.getInstance().veterinarios.indexOf(veterinario1),veterinario);
               System.out.println("El veterinario se actualizo correctamente");
           }
       }
    }

    public static void eliminarVeterinario(String nombre) {
        for(Veterinario veterinario1:Database.getInstance().veterinarios){
           if(veterinario1.getName().equalsIgnoreCase(nombre)){
               Database.getInstance().veterinarios.remove(veterinario1);
               System.out.println("El veterinario se elimino correctamente");
               return;
           }
        }
        System.out.println("El veterinario no existe");
    }

    public static void menuPrincipal() {
        int op;

        do{
            System.out.println("---------Menu Principal----------");
            System.out.println("1. Mascotas");
            System.out.println("2. Veterinarios");
            System.out.println("0. Salir");
            Scanner sc = new Scanner(System.in);
            System.out.println("Ingrese opcion: ");
            op = sc.nextInt();
            sc.nextLine();


            switch (op) {
                case 1:
                    menuMascotas(Database.getInstance().mascotas);
                    break;
                case 2:
                    menuVeterinarios(Database.getInstance().veterinarios);
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        }while(op!=0);
    }

    public static void menuVeterinarios(List<Veterinario> veterinarios) {
        int op;

        do {
            System.out.println("---------Menu Veterinarios----------");
            System.out.println("1. Mostrar veterinarios");
            System.out.println("2. Agregar veterinario");
            System.out.println("3. Actualizar veterinario");
            System.out.println("4. Eliminar veterinario");
            System.out.println("0. Salir");

            Scanner sc = new Scanner(System.in);
            System.out.println("Ingrese opcion: ");
            op = sc.nextInt();
            sc.nextLine();


            switch (op){
                case 1:
                    mostrarVeterinarios(veterinarios);
                    break;
                case 2:
                    System.out.println("Ingrese el nombre del veterinario: ");
                    String nombre = sc.next();
                    System.out.println("Ingrese el telefono del veterinario: ");
                    String telefono = sc.next();
                    System.out.println("Ingrese la direccion del veterinario: ");
                    String direccion = sc.next();
                    agregarVeterinario(new Veterinario.Builder().Name(nombre).adress(direccion).phone(telefono).build());
                    break;
                case 3:
                    System.out.println("Ingrese el nombre del veterinario a actualizar: ");
                    String nombre1 = sc.next();
                    System.out.println("Ingrese el nuevo nombre del veterinario: ");
                    String nombreActualizado = sc.next();
                    System.out.println("Ingrese el nuevo telefono del veterinario: ");
                    String telefonoActualizado = sc.next();
                    System.out.println("Ingrese el nuevo direccion del veterinario: ");
                    String direccionActualizada = sc.next();
                    actualizarVeterinario(nombre1,new Veterinario.Builder().Name(nombreActualizado).adress(direccionActualizada).phone(telefonoActualizado).build());
                    break;
                case 4:
                    System.out.println("Ingrese el nombre del veterinario a eliminar: ");
                    String nombreEliminar = sc.next();
                    eliminarVeterinario(nombreEliminar);
                    break;
                case 0:
                    System.out.println("Salio del menu veterinarios");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }
        }while (op!=0);
    }

    public static void menuMascotas(List<Mascota> mascotas) {
        int op;

        do{

            System.out.println("---------Menu mascotas----------");
            System.out.println("1. Mostrar mascotas");
            System.out.println("2. Agregar mascota");
            System.out.println("3. Mostrar los Schnauzer");
            System.out.println("4. Contar los pinscher");
            System.out.println("0. Salir");

            Scanner sc = new Scanner(System.in);
            System.out.println("Ingrese opcion: ");
            op = sc.nextInt();
            sc.nextLine();


            switch(op){
                case 1:
                    mostrarMascotas(mascotas);
                    break;
                case 2:
                    System.out.println("Ingrese el nombre de la mascota: ");
                    String nombre = sc.next();
                    System.out.println("Ingrese la edad de la mascota: ");
                    int edad = sc.nextInt();
                    System.out.println("Ingrese la raza de la mascota: ");
                    String raza = sc.next();
                    agregarMascota(new Mascota.Builder().name(nombre).age(edad).race(raza).build());
                    break;
                case 3:
                    mostrarLosSchnauzer(mascotas);
                    break;
                case 4:
                    contarLosPinscher(mascotas);
                    break;
                case 0:
                    System.out.println("Salio del menu mascotas");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }

        }while(op!=0);

    }
}
