package interfaz;

public class Encabezado_Usuario_Registrado extends Encabezado_Admin_Registrado_comun {
//	private Button _perfilB;
//	private Button _inicio;
	public Usuario_Registrado _usuarioRegistrado;
	public Encabezado_Admin_Registrado _encabezadoAdminRegistrado;
	public Publicar_un_tweet _publicaruntweet;
	public Retweet_Cita _retweetCita;
	public Ver_mi_perfil _vermiperfil;

	public Encabezado_Usuario_Registrado(Usuario_Registrado usuarioRegistrado) {
		super();
		this._usuarioRegistrado = usuarioRegistrado;
		eliminarElementosAdmin();
	}
	
	public Encabezado_Usuario_Registrado(Encabezado_Admin_Registrado encabezadoAdminRegistrado) {
		super();
		this._encabezadoAdminRegistrado = encabezadoAdminRegistrado;
		eliminarElementosAdmin();
	}
	
	public Encabezado_Usuario_Registrado(Publicar_un_tweet publicaruntweet) {
		super();
		this._publicaruntweet = publicaruntweet;
		eliminarElementosAdmin();
	}
	
	public Encabezado_Usuario_Registrado(Retweet_Cita retweetCita) {
		super();
		this._retweetCita = retweetCita;
		eliminarElementosAdmin();
	}
	
	private void eliminarElementosAdmin() {
		this.getInicioAdmin_BT().setVisible(false);
	}
	
	public void Vermiperfil() {
		throw new UnsupportedOperationException();
	}
}