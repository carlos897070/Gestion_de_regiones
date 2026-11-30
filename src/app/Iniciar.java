package app;

import java.awt.EventQueue;
import view.VistaPrincipal;
import bridge.Presenter;

public class Iniciar 
{
	public static void main(String[] args) 
	{
		EventQueue.invokeLater(new Runnable() 
		{
			public void run() 
			{
				try 
				{
					VistaPrincipal vista = new VistaPrincipal();
					Presenter presenter = new Presenter(vista);
					presenter.iniciarApp();
				} 
				catch (Exception e) 
				{
					e.printStackTrace();
				}
			}
		});
	}
}
