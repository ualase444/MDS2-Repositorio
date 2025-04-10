package interfaz;

public class Encabezado {
	public Acceder_a_Hashtag _accederaHashtag;
	public Ver_tweet_comun _vertweetcomun;
	public Ver_perfil_de_Usuario_comun _verperfildeUsuariocomun;
	public Encabezado_Usuario_No_Registrado _encabezadoUsuarioNoRegistrado;
	public Encabezado_Admin_Registrado _encabezadoAdminRegistrado;

	public Encabezado(Acceder_a_Hashtag accederaHashtag) {
		this._accederaHashtag = accederaHashtag;
	}
	
	public Encabezado(Ver_tweet_comun vertweetcomun) {
		this._vertweetcomun = vertweetcomun;
	}
	
	public Encabezado(Ver_perfil_de_Usuario_comun verperfildeUsuariocomun) {
		this._verperfildeUsuariocomun = verperfildeUsuariocomun;
	}
	
	public void EncabezadoUsuarioNoRegistrado() {
		throw new UnsupportedOperationException();
	}

	public void EncabezadoAdminRegistrado() {
		throw new UnsupportedOperationException();
	}
}