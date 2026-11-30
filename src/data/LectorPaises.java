package data;

import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class LectorPaises {

    private ArrayList<Pais> _paises;

    public LectorPaises() 
    {
        this._paises = new ArrayList<Pais>();
        this.leerJson();
    }

    private void leerJson() {

        Gson gson = new Gson();

        String ruta = "src/data/archivosJson/paises.json";

        try (FileReader reader = new FileReader(ruta)) {

            Type tipoLista = new TypeToken<ArrayList<Pais>>() {}.getType();

            ArrayList<Pais> lista = gson.fromJson(reader, tipoLista);

            if (lista != null) {
                this._paises = lista;
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public Pais buscarPais(String nombre) 
    {
        return _paises.stream()
                .filter(pais -> pais.getNombre().equals(nombre))
                .findFirst()
                .orElse(null);
    }
    
    public ArrayList<String> obtenerNombresPaises() 
    {
        ArrayList<String> nombres = new ArrayList<>();
        
        _paises.stream().forEach(pais -> nombres.add(pais.getNombre()));
        
        return nombres;
    }
}