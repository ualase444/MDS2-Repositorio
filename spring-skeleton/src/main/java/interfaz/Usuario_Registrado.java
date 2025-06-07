package interfaz;

import vistas.VistaUsuarioregistrado;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import twitter.MainView;
//import basededatos.iUsuarioRegistrado;
import twitter.MainView.Pantalla;

public class Usuario_Registrado extends VistaUsuarioregistrado{
//	private Button _listadoDeUsuarios;
//	private Button _listadoDeHahtags;
//	private Button _publicarTweet;
//	private Label _publicarTweetL;
//	private Label _muralTweets;
//	public iUsuarioRegistrado _iUsuarioRegistrado;
	public Mural_de_tweets_principal_Usuario_Registrado _muraldetweetsprincipalUsuarioRegistrado;
	public Lista_HG_US _listaHGUS;
	public Encabezado_Usuario_Registrado _encabezadoUsuarioRegistrado;
	public Publicar_un_tweet _publicaruntweet;

	MainView MainView;
	public Usuario_Registrado(MainView MainView){
		this.MainView = MainView;
		EncabezadoUsuarioRegistrado();
		ListaHGUS();
		MuraldetweetsprincipalUsuarioRegistrado();
		this.getListadoDeHashtagsBT().addClickListener(event -> ListadodeHashtag());
		this.getListadoDeUsuariosBT().addClickListener(event -> Listadodeusuarios());
		this.getPublicarTweetBT().addClickListener(event -> Publicaruntweet());
	}
	
	public void MuraldetweetsprincipalUsuarioRegistrado() {
		this._muraldetweetsprincipalUsuarioRegistrado = new Mural_de_tweets_principal_Usuario_Registrado(null, this);
		this.getMuralTweetsContent().as(VerticalLayout.class).add(this._muraldetweetsprincipalUsuarioRegistrado);
	}

	public void ListaHGUS() {
		this._listaHGUS = new Lista_HG_US(this);
		this.getListadoHG_US_Content().as(VerticalLayout.class).add(this._listaHGUS.redirigirLista(0));
	}

	public void ListadodeHashtag() {
		this.getListadoHG_US_Content().removeAllChildren();
		this.getListadoHG_US_Content().as(VerticalLayout.class).add(this._listaHGUS.redirigirLista(0));
	}

	public void Listadodeusuarios() {
		this.getListadoHG_US_Content().removeAllChildren();
		this.getListadoHG_US_Content().as(VerticalLayout.class).add(this._listaHGUS.redirigirLista(1));
	}

	public void EncabezadoUsuarioRegistrado() {
		this._encabezadoUsuarioRegistrado = new Encabezado_Usuario_Registrado(this);
		this.getEncabezadoContent().add(this._encabezadoUsuarioRegistrado);
	}

	public void Publicaruntweet() {
		this._publicaruntweet = new Publicar_un_tweet(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._publicaruntweet);
	}
}