package Paco;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonArray;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.File;

public class LecturaJson {

    public static void main(String[] args) {
        // --- PARTE 1: LECTURA ---
        try (FileReader reader = new FileReader("datos.json")) {
            // 1. Analizamos el archivo y lo convertimos en un objeto Java
            JsonObject jsonCompleto = JsonParser.parseReader(reader).getAsJsonObject();
            
            // 2. Obtenemos el array "coleccion"
            JsonArray listaDiscos = jsonCompleto.getAsJsonArray("coleccion");

            System.out.println("LECTURA DE JSON:");
            for (int i = 0; i < listaDiscos.size(); i++) {
                JsonObject disco = listaDiscos.get(i).getAsJsonObject();
                String titulo = disco.get("titulo").getAsString();
                double nota = disco.get("valoracion").getAsDouble();
                
                System.out.println("- " + titulo + " (Nota: " + nota + ")");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        // --- PARTE 2: ESCRITURA ---
        try {
            // 1. Creamos el objeto principal
            JsonObject nuevoJson = new JsonObject();
            JsonArray nuevaLista = new JsonArray();

            // 2. Creamos un nuevo disco
            JsonObject nuevoDisco = new JsonObject();
            nuevoDisco.addProperty("id", 3);
            nuevoDisco.addProperty("titulo", "PHASES");
            nuevoDisco.addProperty("grupo", "Chase Atlantic");

            // 3. Lo metemos en la lista y la lista en el objeto raíz
            nuevaLista.add(nuevoDisco);
            nuevoJson.add("coleccion", nuevaLista);

            // 4. Escribimos al archivo con "Pretty Printing" (para que no salga en una sola línea)
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            try (FileWriter writer = new FileWriter("nuevo_disco.json")) {
                gson.toJson(nuevoJson, writer);
            }

            System.out.println("\n¡Archivo JSON escrito correctamente!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}