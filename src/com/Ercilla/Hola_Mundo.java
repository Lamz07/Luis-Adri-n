package com.Ercilla;

public class Hola_Mundo {

        public static void main(String[] args) {
           Mensaje msg = new Mensaje();
           String nombre = msg.SolicitarDatos("Introduce tu nombre:  ");
           String apellidos = msg.SolicitarDatos("Introduce tu apellido: ");
           Persona p1 = new Persona(nombre, apellidos);
           msg.saludar(p1);
        }

}
