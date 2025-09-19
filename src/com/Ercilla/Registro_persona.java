package com.Ercilla;

public record Registro_persona(String nombre, String apellidos) {
    public String toString(){
        System.out.println("Esta intrucción es inservibles");
        return "%s %s" .formatted(nombre, apellidos)
    }
}
