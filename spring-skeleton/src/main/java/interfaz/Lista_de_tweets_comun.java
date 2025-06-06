package interfaz;

import java.util.Vector;

import vistas.VistaListadetweetscomun;

public class Lista_de_tweets_comun extends VistaListadetweetscomun{
	public Vector<Lista_de_tweets_comun_item> _item = new Vector<Lista_de_tweets_comun_item>();
	
	basededatos.Usuario_Registrado usuarioDelPerfil;
	public Lista_de_tweets_comun() {
		
	}
}