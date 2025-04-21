package interfaz;

import twitter.MainView.Pantalla;
import vistas.VistaRetweetcita;

public class Retweet_Cita extends VistaRetweetcita{
//	private Label _repostearUnTweet;
//	private Image _fotoDePerfil;
//	private TextField _escribirRetweet;
//	private TextField _anadirURL;
//	private Button _cancelar;
//	private Button _publicar;
//	private Label _tweetAlQueSeHaceRetweet;
	public Retweet_comun _retweetcomun;
	public Encabezado_Usuario_Registrado _encabezadoUsuarioRegistrado;

	public Retweet_Cita(Retweet_comun retweetcomun) {
		this._retweetcomun = retweetcomun;
		EncabezadoUsuarioRegistrado();
		this.getCancelarBT().addClickListener(event -> {
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(Pantalla.Anterior);
		});
	}
	
	public void Publicarretweet() {
		throw new UnsupportedOperationException();
	}

	public void EncabezadoUsuarioRegistrado() {
		this._encabezadoUsuarioRegistrado = new Encabezado_Usuario_Registrado(this);
		this.getEncabezadoContent().add(this._encabezadoUsuarioRegistrado);
	}
}