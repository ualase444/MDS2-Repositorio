package interfaz;

import basededatos.Hashtag;
import twitter.MainView.Pantalla;
import vistas.VistaListadehashtagsiniciousuarioregistrado_item;

public class Lista_de_Hashtags_Inicio_Usuario_Registrado_item extends VistaListadehashtagsiniciousuarioregistrado_item{
//	private Button _hashtag;
	public Lista_de_Hashtags_Inicio_Usuario_Registrado _listadeHashtagsInicioUsuarioRegistrado;
	public Acceder_a_Hashtag_Usuario_Registrado _accederaHashtagUsuarioRegistrado;

	Hashtag h;
	public Lista_de_Hashtags_Inicio_Usuario_Registrado_item(Lista_de_Hashtags_Inicio_Usuario_Registrado listadeHashtagsInicioUsuarioRegistrado, Hashtag h) {
		this._listadeHashtagsInicioUsuarioRegistrado = listadeHashtagsInicioUsuarioRegistrado;
		this.h = h;
		this.getHashtagBT().setText("#" + this.h.getHashtag());
		this.getHashtagBT().addClickListener(event -> AccederaHashtagUsuarioRegistrado());
	}
	
	public void AccederaHashtagUsuarioRegistrado() {
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(new Acceder_a_Hashtag_Usuario_Registrado(this, this.h));
	}
}