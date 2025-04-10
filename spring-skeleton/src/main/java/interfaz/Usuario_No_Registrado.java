package interfaz;

import vistas.VistaUsuarionoregistrado;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import twitter.MainView;
//import basededatos.iUsuarioNoRegistrado;

public class Usuario_No_Registrado extends VistaUsuarionoregistrado{
//	private Label _listadoDeUsuarios;
//	private Label _listadoDeHashtags;
//	public iUsuarioNoRegistrado _iUsuarioNoRegistrado;
	public Lista_de_Hashtags_Inicio_Usuario_No_Registrado _listadeHashtagsInicioUsuarioNoRegistrado;
	public Listado_de_Usuarios _listadodeUsuarios;
	public Encabezado_Usuario_No_Registrado _encabezadoUsuarioNoRegistrado;

	MainView MainView;
	public Usuario_No_Registrado(MainView MainView){
		this.MainView = MainView;
		EncabezadoUsuarioNoRegistrado();
		ListadeHashtagsInicioUsuarioNoRegistrado();
		ListadodeUsuarios();
	}
	
	public Usuario_No_Registrado(){
		EncabezadoUsuarioNoRegistrado();
		ListadeHashtagsInicioUsuarioNoRegistrado();
		ListadodeUsuarios();
	}
	
	public void ListadeHashtagsInicioUsuarioNoRegistrado() {
		this._listadeHashtagsInicioUsuarioNoRegistrado = new Lista_de_Hashtags_Inicio_Usuario_No_Registrado(this);
		Lista_de_Hashtags_Inicio_Usuario_No_Registrado_item l1 = new Lista_de_Hashtags_Inicio_Usuario_No_Registrado_item(this._listadeHashtagsInicioUsuarioNoRegistrado);
		Lista_de_Hashtags_Inicio_Usuario_No_Registrado_item l2 = new Lista_de_Hashtags_Inicio_Usuario_No_Registrado_item(this._listadeHashtagsInicioUsuarioNoRegistrado);
		this._listadeHashtagsInicioUsuarioNoRegistrado.getContenido().as(VerticalLayout.class).add(l1);
		this._listadeHashtagsInicioUsuarioNoRegistrado.getContenido().as(VerticalLayout.class).add(l2);
		this.getListadoHashtagsContent().as(VerticalLayout.class).add(this._listadeHashtagsInicioUsuarioNoRegistrado);
	}

	public void ListadodeUsuarios() {
		this._listadodeUsuarios = new Listado_de_Usuarios(this);
		Listado_de_Usuarios_item l1 = new Listado_de_Usuarios_item(this._listadodeUsuarios);
		Listado_de_Usuarios_item l2 = new Listado_de_Usuarios_item(this._listadodeUsuarios);
		this._listadodeUsuarios.getContenido().as(VerticalLayout.class).add(l1);
		this._listadodeUsuarios.getContenido().as(VerticalLayout.class).add(l2);
		this.getListadoUsuariosContent().as(VerticalLayout.class).add(this._listadodeUsuarios);
	}

	public void EncabezadoUsuarioNoRegistrado() {
		this._encabezadoUsuarioNoRegistrado = new Encabezado_Usuario_No_Registrado(this);
		this.getEncabezadoContent().add(this._encabezadoUsuarioNoRegistrado);
	}
}