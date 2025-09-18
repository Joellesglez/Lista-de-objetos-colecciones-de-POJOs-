package com.ejercicios.json;

import com.google.gson.Gson;
import java.io.*;
import java.util.Arrays;
import java.util.List;

class Persona {
    String nombre; int edad;
    Persona(String n,int e){ nombre=n; edad=e; }
    @Override public String toString(){ return nombre+" ("+edad+")"; }
}

public class Main {
    public static void main(String[] args) throws IOException {
        Gson gson = new Gson();
        List<Persona> personas = Arrays.asList(
                new Persona("Samuel",27),
                new Persona("Altair",30));
                new Persona("Ana",27);
                new Persona("Samuel",29);

                /* Esta lista de arriba solo va a mostrar dos nombres. Samuel y Altair que son los que está en el archivo json */

        try(FileWriter fw = new FileWriter("personas.json")){
            gson.toJson(personas, fw);
        }

        try(FileReader fr = new FileReader("personas.json")){
            Persona[] cargadas = gson.fromJson(fr, Persona[].class);
            for(Persona p: cargadas) System.out.println(p);
        }
    }
}
