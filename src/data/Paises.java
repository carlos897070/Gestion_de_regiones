package data;

import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class Paises {

    private ArrayList<Pais> paises;

    public Paises() {
        this.paises = new ArrayList<Pais>();
        this.leerJson();
    }

    private void leerJson() {

        Gson gson = new Gson();

        String ruta = "src/data/archivosJson/paises.json";

        try (FileReader reader = new FileReader(ruta)) {

            Type tipoLista = new TypeToken<ArrayList<Pais>>() {}.getType();

            ArrayList<Pais> lista = gson.fromJson(reader, tipoLista);

            if (lista != null) {
                this.paises = lista;
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Pais buscarPais(String nombre) {

        for (Pais pais : paises) {

            if (pais.getNombre().equalsIgnoreCase(nombre)) {
                return pais;
            }
        }

        return null;
    }
}