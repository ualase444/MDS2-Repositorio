package interfaz;

import vistas.VistaAdministrador;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import twitter.MainView;

//import basededatos.iAdministrador;

public class Administrador extends VistaAdministrador {
//	private Label _muralTweetAplicacion;
//	public iAdministrador _iAdministrador;
	public Encabezado_Administrador _encabezadoAdministrador;
	public Mural_de_tweets_Administrador _muraldetweetsAdministrador;

	MainView MainView;
	public Administrador(MainView MainView) {
		this.MainView = MainView;
		EncabezadoAdministrador();
		MuraldetweetsAdministrador();
	}
	
	public void EncabezadoAdministrador() {
		this._encabezadoAdministrador = new Encabezado_Administrador(this);
		this.getEncabezadoContent().add(this._encabezadoAdministrador);
	}

	public void MuraldetweetsAdministrador() {
		this._muraldetweetsAdministrador = new Mural_de_tweets_Administrador(null, this);
		this.getListaTweetsContent().as(VerticalLayout.class).add(this._muraldetweetsAdministrador);
	}
}