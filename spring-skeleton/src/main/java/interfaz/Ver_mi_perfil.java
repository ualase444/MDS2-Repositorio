package interfaz;

public class Ver_mi_perfil extends Ver_perfil_de_Usuario_NR_RE_Admin_comun {
//	private Button _publicarTweet;
//	private Button _listadoDeMenciones;
//	private Button _listadoDeSeguimiento;
//	private Button _listadoDeRetweets;
//	private Dropdown _desplegableEliminarPerfil;
//	private Button _modificarPerfil;
//	private Label _notificaciones;
//	private Label _publicarTweetL;
	public Encabezado_Usuario_Registrado _encabezadoUsuarioRegistrado;
	public Ver_perfil_de_Usuario_NR_RE_Admin _verperfildeUsuarioNRREAdmin;
	public Lista_de_notificaciones _listadenotificaciones;
	public Modificar_perfil _modificarperfil;
	public Publicar_un_tweet _publicaruntweet;

	public Ver_mi_perfil(Encabezado_Usuario_Registrado encabezadoUsuarioRegistrado) {
		this._encabezadoUsuarioRegistrado = encabezadoUsuarioRegistrado;
	}
	
	public Ver_mi_perfil(Ver_perfil_de_Usuario_NR_RE_Admin verperfildeUsuarioNRREAdmin) {
		this._verperfildeUsuarioNRREAdmin = verperfildeUsuarioNRREAdmin;
	}
	
	public void Eliminarperfil() {
		throw new UnsupportedOperationException();
	}

	public void Listadenotificaciones() {
		throw new UnsupportedOperationException();
	}

	public void Listadodemenciones() {
		throw new UnsupportedOperationException();
	}

	public void Listadodeseguimiento() {
		throw new UnsupportedOperationException();
	}

	public void Listadoderetweets() {
		throw new UnsupportedOperationException();
	}

	public void Modificarperfil() {
		throw new UnsupportedOperationException();
	}

	public void Publicaruntweet() {
		throw new UnsupportedOperationException();
	}
}