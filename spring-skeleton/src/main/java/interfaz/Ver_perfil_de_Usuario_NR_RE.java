package interfaz;

import twitter.MainView.TipoUsuario;
import twitter.MainView.Usuario;

public class Ver_perfil_de_Usuario_NR_RE {
	public Ver_perfil_de_Usuario_NR_RE_Admin _verperfildeUsuarioNRREAdmin;
	public Ver_perfil_de_usuario_que_no_me_ha_bloqueado_y_tengo_bloqueado _verperfildeusuarioquenomehabloqueadoytengobloqueado;
	public Ver_perfil_de_Usuario_Usuario_Registrado_normal _verperfildeUsuarioUsuarioRegistradonormal;
	public Ver_perfil_de_Usuario_Usuario_No_Registrado _verperfildeUsuarioUsuarioNoRegistrado;

	public basededatos.Usuario_Registrado u;
	public Ver_perfil_de_Usuario_NR_RE(Ver_perfil_de_Usuario_NR_RE_Admin verperfildeUsuarioNRREAdmin, basededatos.Usuario_Registrado u) {
		this._verperfildeUsuarioNRREAdmin = verperfildeUsuarioNRREAdmin;
		this.u = u;
	}
	
	public Ver_perfil_de_Usuario_NR_RE_comun redirigirVerPerfilUsuario() {
		boolean estaBloqueado = false;
		if (Usuario.tipoUsuario == TipoUsuario.REGISTRADO) {
			basededatos.Usuario_Registrado[] bloqueados = Usuario.user.bloqueados.toArray();
			for (int i = 0; i < bloqueados.length; i++) {
				if (this.u.getId_usuario() == bloqueados[i].getId_usuario()) {
					estaBloqueado = true;
					break;
				}
			}
		}
		if (Usuario.tipoUsuario == TipoUsuario.NO_REGISTRADO) {
			return VerperfildeUsuarioUsuarioNoRegistrado();
		} else if (estaBloqueado) {
			return Verperfildeusuarioquenomehabloqueadoytengobloqueado();
		} else
			return VerperfildeUsuarioUsuarioRegistradonormal();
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