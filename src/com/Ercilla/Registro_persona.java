package com.Ercilla;

public record Registro_persona(String nombre, String apellidos) {
    public String toString(){
        System.out.println("Esta intruccion es inservible")
        //La linea se puede eliminar
        //si
        return "%s %s" .formatted(nombre, apellidos)
    }
}
