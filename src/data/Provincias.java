package data;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

public class Provincias {
	
	private ArrayList<Provincia> provincias;
	
	public Provincias()
	{
		this.provincias = new ArrayList<Provincia>();
	}
	
	public void generarProvincias(String pais)
	{
		// Se limpia la list para que no solo contenga los valores actuales
		this.provincias.clear();
		
		// Se compone el nobre de la ruta con el nombre del pais recibido
		String ruta = "src/data/archivosJson/" + pais + ".json";
		
		this.leerJsonYGuardarEnListaProvincias(ruta);
		
	}

	public ArrayList<Provincia> getProvincias()
	{
		return this.provincias;
	}
	
	public String generarArchivoJsonDeProvincias()
	{
		Gson gson = new GsonBuilder().setPrettyPrinting().create();
		String json = gson.toJson(getProvincias());
		
		return json;
	}
	
	public void guardarJson(String rutaArchivo)
	{
	    try(FileWriter writer = new FileWriter(rutaArchivo))
	    {
	        writer.write(generarArchivoJsonDeProvincias());
	        writer.close();
	        
	    } catch (IOException e) {
			
			e.printStackTrace();
		}
	}
	
	public void leerJsonYGuardarEnListaProvincias(String rutaArchivo)
	{
	    Gson gson = new Gson();

	    try(FileReader reader = new FileReader(rutaArchivo))
	    {
	        Type tipoLista = new TypeToken<ArrayList<Provincia>>(){}.getType();

	        provincias = gson.fromJson(reader, tipoLista);
	        
	    } catch (FileNotFoundException e) {
			
			e.printStackTrace();
			
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	}
	
}

