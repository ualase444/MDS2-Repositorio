package interfaz;

import twitter.MainView.Pantalla;
import twitter.MainView.Usuario;

public class Ver_perfil_de_usuario_que_no_me_ha_bloqueado_y_tengo_bloqueado extends Ver_perfil_de_Usuario_NR_RE_comun {
//	private Button _desbloquear;
	public Ver_perfil_de_Usuario_NR_RE _verperfildeUsuarioNRRE;

	public Ver_perfil_de_usuario_que_no_me_ha_bloqueado_y_tengo_bloqueado(Ver_perfil_de_Usuario_NR_RE verperfildeUsuarioNRRE, basededatos.Usuario_Registrado u) {
		super(u);
		this._verperfildeUsuarioNRRE = verperfildeUsuarioNRRE;
		this.getSeguirUsuario_BT().setVisible(false);
		this.getSeguirUsuario_NR_BT().setVisible(false);
		this.getBloquearUsuario_NR_BT().setVisible(false);
		this.getBloquearUsuario_BT().setText("Desbloquear");
		
		this.getBloquearUsuario_BT().addClickListener(event -> Desbloquear());
	}
	
	public void Desbloquear() {
		basededatos.Usuario_Registrado aux = Usuario.iUsuarioRegistrado.desbloquear(Usuario.user.getId_usuario(), this.u.getId_usuario());
		if (aux != null) {
			Usuario.user = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(Usuario.user.getId_usuario());
			this.u = Usuario.iUsuarioRegistrado.obtenerUsuarioByID(this.u.getId_usuario());
			Ver_perfil_de_Usuario recarga = new Ver_perfil_de_Usuario((Listado_de_Usuarios_item) null, this.u);
			Pantalla.MainView.removeAll();
			Pantalla.MainView.add(recarga.redirigirVerPerfilUsuario());
		}
	}
}