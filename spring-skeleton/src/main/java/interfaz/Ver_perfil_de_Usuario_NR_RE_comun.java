package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;


import basededatos.Usuario_Registrado;

public class Ver_perfil_de_Usuario_NR_RE_comun extends Ver_perfil_de_Usuario_NR_RE_Admin_comun {
//	private Label _listadoDeUsuarios;
	public Listado_de_Usuarios _listadodeUsuarios;

	public Ver_perfil_de_Usuario_NR_RE_comun(Usuario_Registrado u) {
		super(u);
		this.getBanearUsuario_BT().setVisible(false);
		this.getEliminarUsuario_BT().setVisible(false);
		this.getModificarPerfil_BT().setVisible(false);
		this.getEliminarPerfil_BT().setVisible(false);
		this.getNotificacionesTexto_H3().setVisible(false);
		this.getMenciones_BT().setVisible(false);
		this.getSeguimiento_BT().setVisible(false);
		this.getRetweets_BT().setVisible(false);
		this.getNotificacionesContent().setVisible(false);
		this.getPublicarTweet_LY().setVisible(false);
		
		ListadodeUsuarios();
	}
	
	public void ListadodeUsuarios() {
		this._listadodeUsuarios = new Listado_de_Usuarios(this);
		this.getListadoUsuariosContent().as(VerticalLayout.class).add(this._listadodeUsuarios);
	}
}