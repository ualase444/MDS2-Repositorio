package interfaz;

import vistas.VistaListadehashtagsiniciousuarioregistrado_item;
import diagrama_bd.Hashtag;

public class Lista_de_Hashtags_Inicio_Usuario_Registrado_item extends VistaListadehashtagsiniciousuarioregistrado_item{
//	private Button _hashtag;
	public Lista_de_Hashtags_Inicio_Usuario_Registrado _listadeHashtagsInicioUsuarioRegistrado;
	public Acceder_a_Hashtag_Usuario_Registrado _accederaHashtagUsuarioRegistrado;

	public Lista_de_Hashtags_Inicio_Usuario_Registrado_item(Lista_de_Hashtags_Inicio_Usuario_Registrado listadeHashtagsInicioUsuarioRegistrado, Hashtag h) {
		this._listadeHashtagsInicioUsuarioRegistrado = listadeHashtagsInicioUsuarioRegistrado;
	}
	
	public void AccederaHashtagUsuarioRegistrado() {
		throw new UnsupportedOperationException();
	}
}