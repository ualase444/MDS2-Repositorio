package interfaz;

import vistas.VistaAdministrador;
import twitter.MainView;

//import basededatos.iAdministrador;

public class Administrador extends VistaAdministrador {
	MainView MainView;
	public Administrador(MainView MainView) {
		this.MainView = MainView;
	}

//	private Label _muralTweetAplicacion;
//	public iAdministrador _iAdministrador;
	public Encabezado_Administrador _encabezadoAdministrador;
	public Mural_de_tweets_Administrador _muraldetweetsAdministrador;

	public void EncabezadoAdministrador() {
		throw new UnsupportedOperationException();
	}

	public void MuraldetweetsAdministrador() {
		throw new UnsupportedOperationException();
	}
}