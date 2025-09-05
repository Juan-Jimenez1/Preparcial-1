package co.edu.uniquindio.poo.model;

import java.util.ArrayList;
import java.util.List;

public class Database {
    public List<Veterinario> veterinarios= new ArrayList<>();
    public List<Mascota> mascotas=new ArrayList<>();
    public static Database database;


     private Database() {
        mascotas.add(new Mascota.Builder().name("Fifí").age(5).race("pinscher").build());
        mascotas.add(new Mascota.Builder().name("Lupe").age(13).race("Schnauzer").build());
        mascotas.add(new Mascota.Builder().name("Tomy").age(7).race("pitbull").build());
        mascotas.add(new Mascota.Builder().name("Princesa").age(3).race("Schnauzer").build());
        veterinarios.add(new Veterinario.Builder().Name("Lucy Fernandez").adress("Calle 6 6-66").phone("333606666").build());
    }

    public static Database getInstance() {
        if(database == null){
            database= new Database();
        }
        return database;
    }
}
