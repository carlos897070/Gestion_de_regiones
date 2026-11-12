package app;

import java.awt.EventQueue;

import view.VistaPrincipal;
import model.Grafo;
import bridge.Presenter;

public class Main 
{
	
	public static void main(String[] args) 
	{
		
		EventQueue.invokeLater(new Runnable() 
		{
			
			public void run() 
			{
				
				try 
				{
					Grafo grafo = new Grafo();
					VistaPrincipal vista = new VistaPrincipal();
					Presenter presenter = new Presenter(grafo, vista);
					presenter.iniciarApp();
					vista.getFrame().setVisible(true);
					
				} 
				catch (Exception e) 
				{
					e.printStackTrace();
				}
			}
		});
	}

}
