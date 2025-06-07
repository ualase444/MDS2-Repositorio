package interfaz;

import basededatos.Hashtag;
import twitter.MainView.Pantalla;
import twitter.MainView.TipoUsuario;
import twitter.MainView.Usuario;
import vistas.VistaListadehashtagsiniciousuarionoregistrado_item;

public class Lista_de_Hashtags_Inicio_Usuario_No_Registrado_item extends VistaListadehashtagsiniciousuarionoregistrado_item{
//	private Button _hashtag;
	public Lista_de_Hashtags_Inicio_Usuario_No_Registrado _listadeHashtagsInicioUsuarioNoRegistrado;
	public Acceder_a_Hashtag_Usuario_No_Registrado _accederaHashtagUsuarioNoRegistrado;
	
	Hashtag h;
	public Lista_de_Hashtags_Inicio_Usuario_No_Registrado_item(Lista_de_Hashtags_Inicio_Usuario_No_Registrado listadeHashtagsInicioUsuarioNoRegistrado, Hashtag h) {
		this._listadeHashtagsInicioUsuarioNoRegistrado = listadeHashtagsInicioUsuarioNoRegistrado;
		this.h = h;
		this.getHashtagBT().setText("#" + this.h.getHashtag());
		this.getHashtagBT().addClickListener(event -> AccederaHashtagUsuarioNoRegistrado());
	}
	
	public void AccederaHashtagUsuarioNoRegistrado() {
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(new Acceder_a_Hashtag_Usuario_No_Registrado(this, this.h));
	}
}