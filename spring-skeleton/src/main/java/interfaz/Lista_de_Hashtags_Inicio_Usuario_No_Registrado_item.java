package interfaz;

import vistas.VistaListadehashtagsiniciousuarionoregistrado_item;
import diagrama_bd.Hashtag;

public class Lista_de_Hashtags_Inicio_Usuario_No_Registrado_item extends VistaListadehashtagsiniciousuarionoregistrado_item{
//	private Button _hashtag;
	public Lista_de_Hashtags_Inicio_Usuario_No_Registrado _listadeHashtagsInicioUsuarioNoRegistrado;
	public Acceder_a_Hashtag_Usuario_No_Registrado _accederaHashtagUsuarioNoRegistrado;
	
	Hashtag h;
	public Lista_de_Hashtags_Inicio_Usuario_No_Registrado_item(Lista_de_Hashtags_Inicio_Usuario_No_Registrado listadeHashtagsInicioUsuarioNoRegistrado, Hashtag h) {
		this._listadeHashtagsInicioUsuarioNoRegistrado = listadeHashtagsInicioUsuarioNoRegistrado;
		this.h = h;
	}
	
	public void AccederaHashtagUsuarioNoRegistrado() {
		throw new UnsupportedOperationException();
	}
}