package interfaz;

import com.vaadin.flow.component.html.Image;

import twitter.MainView;
import twitter.MainView.Pantalla;
import twitter.MainView.Usuario;

public class Encabezado_Usuario_Registrado extends Encabezado_Admin_Registrado_comun {
//	private Button _perfilB;
//	private Button _inicio;
	public Usuario_Registrado _usuarioRegistrado;
	public Encabezado_Admin_Registrado _encabezadoAdminRegistrado;
	public Publicar_un_tweet _publicaruntweet;
	public Retweet_Cita _retweetCita;
	public Ver_mi_perfil _vermiperfil;
	public Modificar_perfil _modificarperfil;
	
	public Encabezado_Usuario_Registrado(Usuario_Registrado usuarioRegistrado) {
		super();
		this._usuarioRegistrado = usuarioRegistrado;
		inicializar();
	}
	
	public Encabezado_Usuario_Registrado(Encabezado_Admin_Registrado encabezadoAdminRegistrado) {
		super();
		this._encabezadoAdminRegistrado = encabezadoAdminRegistrado;
		inicializar();
	}
	
	public Encabezado_Usuario_Registrado(Publicar_un_tweet publicaruntweet) {
		super();
		this._publicaruntweet = publicaruntweet;
		inicializar();
	}
	
	public Encabezado_Usuario_Registrado(Retweet_Cita retweetCita) {
		super();
		this._retweetCita = retweetCita;
		inicializar();
	}
	
	public Encabezado_Usuario_Registrado(Modificar_perfil modificarperfil) {
		super();
		this._modificarperfil = modificarperfil;
		inicializar();
	}
	
	private void inicializar() {
		Image imagen = new Image(Usuario.user.getFotoPerfilURL(), "Error Carga IMG");
		imagen.setWidth("40px");
		imagen.setHeight("40px");
		this.getVerMiPerfil_BT().setIcon(imagen);
		eliminarElementosAdmin();
		this.getInicioUR_BT().addClickListener(event -> {
			this._usuarioRegistrado = new Usuario_Registrado((MainView) Pantalla.MainView);
			Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(this._usuarioRegistrado);
		});
		this.getVerMiPerfil_BT().addClickListener(event -> Vermiperfil());
	}
	
	private void eliminarElementosAdmin() {
		this.getInicioAdmin_BT().setVisible(false);
	}
	
	public void Vermiperfil() {
		this._vermiperfil = new Ver_mi_perfil(this, Usuario.user);
		Pantalla.Anterior = Pantalla.MainView.getComponentAt(0);
		Pantalla.MainView.removeAll();
		Pantalla.MainView.add(this._vermiperfil);
	}
}