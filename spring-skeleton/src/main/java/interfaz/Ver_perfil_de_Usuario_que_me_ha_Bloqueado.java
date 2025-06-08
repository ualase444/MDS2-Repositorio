package interfaz;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import basededatos.Usuario_Registrado;
import twitter.MainView.Usuario;

public class Ver_perfil_de_Usuario_que_me_ha_Bloqueado extends Ver_perfil_de_Usuario_comun {
//	private Button _bloquearUsuario;
	public Ver_perfil_de_Usuario _verperfildeUsuario;
	public Listado_de_Usuarios _listadodeUsuarios;

	public Ver_perfil_de_Usuario_que_me_ha_Bloqueado(Ver_perfil_de_Usuario verperfildeUsuario, basededatos.Usuario_Registrado u) {
		super(u);
		this._verperfildeUsuario = verperfildeUsuario;
		this.getBanearUsuario_BT().setVisible(false);
		this.getBloquearUsuario_NR_BT().setVisible(false);
		this.getDescripcion_LB().setVisible(false);
		this.getFechaRegistro_LB().setVisible(false);
		this.getSeguidoresTexto_LB().setVisible(false);
		this.getNumSeguidores_LB().setVisible(false);
		this.getSeguidosTexto_LB().setVisible(false);
		this.getNumSeguidos_LB().setVisible(false);
		this.getSeguirUsuario_BT().setVisible(false);
		this.getSeguirUsuario_NR_BT().setVisible(false);
		this.getEliminarPerfil_BT().setVisible(false);
		this.getModificarPerfil_BT().setVisible(false);
		this.getEliminarUsuario_BT().setVisible(false);
		this.getTweets_BT().setVisible(false);
		this.getTweetsMeGusta_BT().setVisible(false);
		this.getNotificacionesTexto_H3().setVisible(false);
		this.getMenciones_BT().setVisible(false);
		this.getSeguimiento_BT().setVisible(false);
		this.getRetweets_BT().setVisible(false);
		this.getNotificacionesContent().setVisible(false);
		this.getPublicarTweet_LY().setVisible(false);
		
		boolean tengoBloqueado = false;
		basededatos.Usuario_Registrado[] usuariosBloqueados = Usuario.user.bloqueados.toArray();
		for (int i = 0; i < usuariosBloqueados.length; i++) {
			if (this.u.getId_usuario() == usuariosBloqueados[i].getId_usuario()) {
				tengoBloqueado = true;
				System.out.println("tus muertos");
				break;
			}
		}
		if (tengoBloqueado) {
			this.getBloquearUsuario_BT().setText("Bloquear");
		} else {
			this.getBloquearUsuario_BT().setText("Desbloquear");
		}
		
		ListadodeUsuarios();
		this.getBloquearUsuario_BT().addClickListener(event -> BloquearUsuarioquemehabloqueado());
		
		}
	
	public void ListadodeUsuarios() {
		this._listadodeUsuarios = new Listado_de_Usuarios(this);
		this.getListadoUsuariosContent().as(VerticalLayout.class).add(this._listadodeUsuarios);
	}

	public void BloquearUsuarioquemehabloqueado() {	
		boolean tengoBloqueado = false;
		basededatos.Usuario_Registrado[] usuariosBloqueados = Usuario.user.bloqueados.toArray();
		for (int i = 0; i < usuariosBloqueados.length; i++) {
			if (this.u.getId_usuario() == usuariosBloqueados[i].getId_usuario()) {
				tengoBloqueado = true;
				break;
			}
		}

		if (tengoBloqueado) {
			Usuario.iUsuarioRegistrado.bloquear(Usuario.user.getId_usuario(), this.u.getId_usuario());
			
			Usuario.user = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(Usuario.user.getId_usuario());
			this.u = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(this.u.getId_usuario());
			this.getBloquearUsuario_BT().setText("Desbloquear");
			tengoBloqueado = false;
		} else {
			Usuario.iUsuarioRegistrado.desbloquear(Usuario.user.getId_usuario(), this.u.getId_usuario());
			
			Usuario.user = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(Usuario.user.getId_usuario());
			this.u = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(this.u.getId_usuario());
			this.getBloquearUsuario_BT().setText("Bloquear");
			tengoBloqueado = true;
		}
	}
}