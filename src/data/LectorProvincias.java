package data;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class LectorProvincias {
	
	private ArrayList<Provincia> _provincias;
	
	public LectorProvincias()
	{
		this._provincias = new ArrayList<Provincia>();
	}
	
	public void generarProvincias(String pais)
	{
		this._provincias.clear();
		
		String ruta = "src/data/archivosJson/" + pais + ".json";
		
		leerJsonYGuardarEnListaProvincias(ruta);
	}
	
	private void leerJsonYGuardarEnListaProvincias(String rutaArchivo)
	{
	    Gson gson = new Gson();

	    try(FileReader reader = new FileReader(rutaArchivo))
	    {
	        Type tipoLista = new TypeToken<ArrayList<Provincia>>(){}.getType();

	        _provincias = gson.fromJson(reader, tipoLista);
	        
	    } catch (FileNotFoundException e) {
			
			e.printStackTrace();
			
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	}

	public ArrayList<Provincia> getProvincias()
	{
		return this._provincias;
	}
	
}

