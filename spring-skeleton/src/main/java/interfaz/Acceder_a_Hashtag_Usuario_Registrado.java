package interfaz;

import basededatos.Hashtag;

public class Acceder_a_Hashtag_Usuario_Registrado extends Acceder_a_Hashtag {
	public Lista_de_Hashtags_Inicio_Usuario_Registrado_item _listadeHashtagsInicioUsuarioRegistrado;
	
	public Acceder_a_Hashtag_Usuario_Registrado(Lista_de_Hashtags_Inicio_Usuario_Registrado_item listadeHashtagsInicioUsuarioRegistrado, Hashtag h) {
		super(h);
		this._listadeHashtagsInicioUsuarioRegistrado = listadeHashtagsInicioUsuarioRegistrado;
	}
	
}