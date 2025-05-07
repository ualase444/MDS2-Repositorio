package interfaz;

import diagrama_bd.Usuario_Registrado;
import twitter.MainView.Pantalla;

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

	public Ver_mi_perfil(Encabezado_Usuario_Registrado encabezadoUsuarioRegistrado, Usuario_Registrado u) {
		super(u);
		this._encabezadoUsuarioRegistrado = encabezadoUsuarioRegistrado;
		inicializar();
	}
	
	public Ver_mi_perfil(Ver_perfil_de_Usuario_NR_RE_Admin verperfildeUsuarioNRREAdmin, Usuario_Registrado u) {
		super(u);
		this._verperfildeUsuarioNRREAdmin = verperfildeUsuarioNRREAdmin;
		inicializar();
	}
	
	private void inicializar(){
		this.getSeguirUsuario_BT().setVisible(false);
		this.getSeguirUsuario_NR_BT().setVisible(false);
		this.getBloquearUsuario_BT().setVisible(false);
		this.getBloquearUsuario_NR_BT().setVisible(false);
		this.getBanearUsuario_BT().setVisible(false);
		this.getEliminarUsuario_BT().setVisible(false);
		
		Listadenotificaciones();
		this.getModificarPerfil_BT().addClickListener(event -> Modificarperfil());
		this.getEliminarPerfil_BT().addClickListener(event -> Eliminarperfil());
		this.getMenciones_BT().addClickListener(event -> Listadodemenciones());
		this.getSeguimiento_BT().addClickListener(event -> Listadodeseguimiento());
		this.getRetweets_BT().addClickListener(event -> Listadoderetweets());
		this.getPublicarTweet_BT().addClickListener(event -> Publicaruntweet());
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
		this._modificarperfil = new Modificar_perfil(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._modificarperfil);
	}

	public void Publicaruntweet() {
		this._publicaruntweet = new Publicar_un_tweet(this);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._publicaruntweet);
	}
}