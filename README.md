#   Lista de objetos (colecciones de POJOs)
#  Descripción
Proyecto Java (Java 17 + Maven) que muestra cómo serializar y deserializar una colección de objetos en JSON usando Gson. Se crea una lista de objetos Persona, se guarda en un archivo personas.json y luego se lee para mostrar cada persona en consola.


#  Requisitos
Java 17 o superior
Maven 3 o superior
Conexión a Internet para que Maven descargue la dependencia de Gson.


#  Estructura del proyecto
Colecciones/
 ├─ pom.xml
 └─ src/
     └─ main/
         └─ java/
             └─ com/
                 └─ ejercicios/
                     └─ json/
                         ├─ Main.java
                         └─ Persona.java

Dependencia principal (pom.xml)
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.10.1</version>
</dependency>
Código principal
Persona.java
package com.ejercicios.json;

public class Persona {
    private String nombre;
    private int edad;

    public Persona() {} // requerido por Gson
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    @Override
    public String toString() {
        return nombre + " (" + edad + ")";
    }
}
Main.java
package com.ejercicios.json;

import com.google.gson.Gson;
import java.io.*;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        Gson gson = new Gson();
        List<Persona> personas = Arrays.asList(
            new Persona("Ana", 20),
            new Persona("Luis", 30)
        );

        // Guardar lista en personas.json
        try (Writer w = new FileWriter("personas.json")) {
            gson.toJson(personas, w);
        }

        // Leer lista desde personas.json
        try (Reader r = new FileReader("personas.json")) {
            Persona[] cargadas = gson.fromJson(r, Persona[].class);
            for (Persona p : cargadas) {
                System.out.println(p);
            }
        }
    }
}
#  Ejemplo de salida
Samuel (27)
Altair (30)

#  Contenido del archivo personas.json
[
  {"nombre":"Samuel","edad":27},
  {"nombre":"Altair","edad":30}
]


#  Pasos para ejecutar
Abrir la carpeta en IntelliJ IDEA (File > Open…).
Abrir Main.java y pulsar Run ▶️. Maven descargará automáticamente la dependencia Gson.
Buenas prácticas y sugerencias
Usar GsonBuilder().setPrettyPrinting() para generar JSON legible.
Especificar codificación UTF-8 en los FileWriter/FileReader para evitar problemas de acentos.
Validar que el archivo existe antes de leerlo y manejar excepciones adecuadamente.
Este ejercicio demuestra cómo manejar colecciones de POJOs en JSON de manera sencilla y escalable.
