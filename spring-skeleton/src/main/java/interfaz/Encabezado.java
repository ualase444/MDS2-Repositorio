package interfaz;

public class Encabezado {
	public Acceder_a_Hashtag _accederaHashtag;
	public Ver_tweet_comun _vertweetcomun;
	public Ver_perfil_de_Usuario_comun _verperfildeUsuariocomun;
	public Encabezado_Usuario_No_Registrado _encabezadoUsuarioNoRegistrado;
	public Encabezado_Admin_Registrado _encabezadoAdminRegistrado;

	public void EncabezadoUsuarioNoRegistrado() {
		throw new UnsupportedOperationException();
	}

	public void EncabezadoAdminRegistrado() {
		throw new UnsupportedOperationException();
	}
}