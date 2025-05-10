package interfaz;

import diagrama_bd.Usuario_Registrado;
import twitter.MainView.TipoUsuario;
import twitter.MainView.Usuario;

public class Ver_perfil_de_Usuario_NR_RE {
	public Ver_perfil_de_Usuario_NR_RE_Admin _verperfildeUsuarioNRREAdmin;
	public Ver_perfil_de_usuario_que_no_me_ha_bloqueado_y_tengo_bloqueado _verperfildeusuarioquenomehabloqueadoytengobloqueado;
	public Ver_perfil_de_Usuario_Usuario_Registrado_normal _verperfildeUsuarioUsuarioRegistradonormal;
	public Ver_perfil_de_Usuario_Usuario_No_Registrado _verperfildeUsuarioUsuarioNoRegistrado;

	
	Usuario_Registrado u;
	public Ver_perfil_de_Usuario_NR_RE(Ver_perfil_de_Usuario_NR_RE_Admin verperfildeUsuarioNRREAdmin, Usuario_Registrado u) {
		this._verperfildeUsuarioNRREAdmin = verperfildeUsuarioNRREAdmin;
		this.u = u;
	}
	
	public Ver_perfil_de_Usuario_NR_RE_comun redirigirVerUsuario() {
		if (Usuario.tipoUsuario == TipoUsuario.NO_REGISTRADO) {
			return VerperfildeUsuarioUsuarioNoRegistrado();
		} else if (Usuario.user.bloqueados.contains(u)) {
			return Verperfildeusuarioquenomehabloqueadoytengobloqueado();
		} else
			return VerperfildeUsuarioUsuarioNoRegistrado();
	}
	
	public Ver_perfil_de_usuario_que_no_me_ha_bloqueado_y_tengo_bloqueado Verperfildeusuarioquenomehabloqueadoytengobloqueado() {
		throw new UnsupportedOperationException();
	}

	public Ver_perfil_de_Usuario_Usuario_Registrado_normal VerperfildeUsuarioUsuarioRegistradonormal() {
		throw new UnsupportedOperationException();
	}

	public Ver_perfil_de_Usuario_Usuario_No_Registrado VerperfildeUsuarioUsuarioNoRegistrado() {
		throw new UnsupportedOperationException();
	}
}