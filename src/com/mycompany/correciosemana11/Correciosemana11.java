/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.correciosemana11;

/**
 *
 * @author Will Mzzl
 */
import java. util.*; // List, Set, Map, HashSet, ArrayList, HashMap
import java.util.Objects; // Para el hashCode()

public class Correciosemana11 {
    
   public static void main(String[] args) {

        // LISTA de nombres

        List<String> nombres = new ArrayList<>();

        nombres.add("Ana");

        nombres.add("Luis");

        nombres.add("Ana");



        // Corregimos el rango 

        System.out.println("Elemento en posición 2: " + nombres.get(2));

        // Error: comparación de cadenas con == en lugar de equals

        String buscado = new String("Ana");

        if (buscado.equals("Ana")){

            System.out.println("Encontrado");
        }

        // MAPA de teléfonos

        Map<String, String> telefonos = new HashMap<>();

        telefonos.put("Ana", "0991111111");

        telefonos.put("Luis", "0992222222");

        telefonos.put("Ana", "0993333333"); // sobrescribe sin control



        // Corregimos el error de clave inexistente
        if (telefonos.containsKey("Bea")) {
            System.out.println("Bea: " + telefonos.get("Bea")); 
        } else {
            System.out.println("Bea no tiene telefono registrado");
        }


        // SET de inscritos (debería no permitir duplicados lógicos)

        Set<Alumno> inscritos = new HashSet<>();

        inscritos.add(new Alumno(1, "Ana"));

        inscritos.add(new Alumno(2, "Luis"));

        inscritos.add(new Alumno(1, "Ana")); // duplicado lógico



        System.out.println("Tamaño del Set: " + inscritos.size());

        System.out.println(inscritos);

    }

}



class Alumno {

    int id;

    String nombre;

    Alumno(int id, String nombre) {
        this.id = id; 
        this.nombre = nombre;
    }
    
    
    // Para que HashSet reconozca duplicados lógicos
    
@Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Alumno alumno = (Alumno) obj;
        return id == alumno.id && nombre.equals(alumno.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nombre);
    }

    @Override
    public String toString() {
        return "Alumno{id=" + id + ", nombre='" + nombre + "'}";
    }
}