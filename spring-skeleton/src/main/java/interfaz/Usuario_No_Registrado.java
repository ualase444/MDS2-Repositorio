package interfaz;

import vistas.VistaUsuarionoregistrado;
import twitter.MainView;
//import basededatos.iUsuarioNoRegistrado;

public class Usuario_No_Registrado extends VistaUsuarionoregistrado{
//	private Label _listadoDeUsuarios;
//	private Label _listadoDeHashtags;
//	public iUsuarioNoRegistrado _iUsuarioNoRegistrado;
	public Lista_de_Hashtags_Inicio_Usuario_No_Registrado _listadeHashtagsInicioUsuarioNoRegistrado;
	public Listado_de_Usuarios _listadodeUsuarios;
	public Encabezado_Usuario_No_Registrado _encabezadoUsuarioNoRegistrado;

	MainView MainView;
	public Usuario_No_Registrado(MainView MainView){
		this.MainView = MainView;
	}
	
	public void ListadeHashtagsInicioUsuarioNoRegistrado() {
		throw new UnsupportedOperationException();
	}

	public void ListadodeUsuarios() {
		throw new UnsupportedOperationException();
	}

	public void EncabezadoUsuarioNoRegistrado() {
		throw new UnsupportedOperationException();
	}
}