package com.Ercilla;

public record Registro_persona(String nombre, String apellidos) {
    public String toString(){
        return "%s %s" .formatted(nombre, apellidos)
    }
}
