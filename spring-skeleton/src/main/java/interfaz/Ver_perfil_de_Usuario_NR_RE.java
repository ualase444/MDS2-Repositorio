package interfaz;

import twitter.MainView.TipoUsuario;
import twitter.MainView.Usuario;

public class Ver_perfil_de_Usuario_NR_RE {
	public Ver_perfil_de_Usuario_NR_RE_Admin _verperfildeUsuarioNRREAdmin;
	public Ver_perfil_de_usuario_que_no_me_ha_bloqueado_y_tengo_bloqueado _verperfildeusuarioquenomehabloqueadoytengobloqueado;
	public Ver_perfil_de_Usuario_Usuario_Registrado_normal _verperfildeUsuarioUsuarioRegistradonormal;
	public Ver_perfil_de_Usuario_Usuario_No_Registrado _verperfildeUsuarioUsuarioNoRegistrado;

	public diagrama_bd.Usuario_Registrado u;
	public Ver_perfil_de_Usuario_NR_RE(Ver_perfil_de_Usuario_NR_RE_Admin verperfildeUsuarioNRREAdmin, diagrama_bd.Usuario_Registrado u) {
		this._verperfildeUsuarioNRREAdmin = verperfildeUsuarioNRREAdmin;
		this.u = u;
	}
	
	public Ver_perfil_de_Usuario_NR_RE_comun redirigirVerPerfilUsuario() {
		if (Usuario.tipoUsuario == TipoUsuario.NO_REGISTRADO) {
			return VerperfildeUsuarioUsuarioNoRegistrado();
		} else if (Usuario.user.bloqueados.contains(u)) {
			return Verperfildeusuarioquenomehabloqueadoytengobloqueado();
		} else
			return VerperfildeUsuarioUsuarioNoRegistrado();
	}
	
	public Ver_perfil_de_usuario_que_no_me_ha_bloqueado_y_tengo_bloqueado Verperfildeusuarioquenomehabloqueadoytengobloqueado() {
		this._verperfildeusuarioquenomehabloqueadoytengobloqueado = new Ver_perfil_de_usuario_que_no_me_ha_bloqueado_y_tengo_bloqueado(this, this.u);
		return this._verperfildeusuarioquenomehabloqueadoytengobloqueado;
	}

	public Ver_perfil_de_Usuario_Usuario_Registrado_normal VerperfildeUsuarioUsuarioRegistradonormal() {
		this._verperfildeUsuarioUsuarioRegistradonormal = new Ver_perfil_de_Usuario_Usuario_Registrado_normal(this, this.u);
		return this._verperfildeUsuarioUsuarioRegistradonormal;
	}

	public Ver_perfil_de_Usuario_Usuario_No_Registrado VerperfildeUsuarioUsuarioNoRegistrado() {
		this._verperfildeUsuarioUsuarioNoRegistrado = new Ver_perfil_de_Usuario_Usuario_No_Registrado(this, this.u);
		return this._verperfildeUsuarioUsuarioNoRegistrado;
	}
}