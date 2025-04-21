package interfaz;

import vistas.VistaPublicaruntweet;

public class Publicar_un_tweet extends VistaPublicaruntweet{
//	private Image _fotoDePerfil;
//	private TextField _escribirTweet;
//	private TextField _anadirURL;
//	private Button _publicar;
//	private Label _titulo;
	public Usuario_Registrado _usuarioRegistrado;
	public Ver_mi_perfil _vermiperfil;
	public Encabezado_Usuario_Registrado _encabezadoUsuarioRegistrado;

	public Publicar_un_tweet(Usuario_Registrado usuarioRegistrado) {
		this._usuarioRegistrado = usuarioRegistrado;
		inicializar();
	}
	
	public Publicar_un_tweet(Ver_mi_perfil vermiperfil) {
		this._vermiperfil = vermiperfil;
		inicializar();
	}
	
	private void inicializar() {
		EncabezadoUsuarioRegistrado();
	}
	
	public void Publicartweet() {
		throw new UnsupportedOperationException();
	}

	public void EncabezadoUsuarioRegistrado() {
		this._encabezadoUsuarioRegistrado = new Encabezado_Usuario_Registrado(this);
		this.getEncabezadoContent().add(this._encabezadoUsuarioRegistrado);
	}
}