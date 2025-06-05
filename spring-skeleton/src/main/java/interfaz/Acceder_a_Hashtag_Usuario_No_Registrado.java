package interfaz;

import basededatos.Hashtag;

public class Acceder_a_Hashtag_Usuario_No_Registrado extends Acceder_a_Hashtag {
	public Lista_de_Hashtags_Inicio_Usuario_No_Registrado_item _listadeHashtagsInicioUsuarioNoRegistrado;
	
	public Acceder_a_Hashtag_Usuario_No_Registrado(Lista_de_Hashtags_Inicio_Usuario_No_Registrado_item listadeHashtagsInicioUsuarioNoRegistrado, Hashtag h) {
		super(h);
		this._listadeHashtagsInicioUsuarioNoRegistrado = listadeHashtagsInicioUsuarioNoRegistrado;
	}
	
}