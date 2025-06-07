package interfaz;

import twitter.MainView.Usuario;

public class Ver_perfil_de_Usuario {
	public Lista_de_tweets_comun_item _listadetweetscomun;
	public Lista_de_comentarios_comun_item _listadecomentarioscomun;
	public Ver_tweet_comun _vertweetcomun;
	public Listado_de_Usuarios_item _listadodeUsuarios;
	public Ver_perfil_de_Usuario_que_me_ha_Bloqueado _verperfildeUsuarioquemehaBloqueado;
	public Ver_perfil_de_Usuario_NR_RE_Admin _verperfildeUsuarioNRREAdmin;

	public basededatos.Usuario_Registrado u;
	public Ver_perfil_de_Usuario(Lista_de_tweets_comun_item listadetweetscomun, basededatos.Usuario_Registrado u) {
		this._listadetweetscomun = listadetweetscomun;
		this.u = u;
	}
	
	public Ver_perfil_de_Usuario(Lista_de_comentarios_comun_item listadecomentarioscomun, basededatos.Usuario_Registrado u) {
		this._listadecomentarioscomun = listadecomentarioscomun;
		this.u = u;
	}
	
	public Ver_perfil_de_Usuario(Ver_tweet_comun vertweetcomun, basededatos.Usuario_Registrado u) {
		this._vertweetcomun = vertweetcomun;
		this.u = u;
	}
	
	public Ver_perfil_de_Usuario(Listado_de_Usuarios_item listadodeUsuarios, basededatos.Usuario_Registrado u) {
		this._listadodeUsuarios = listadodeUsuarios;
		this.u = u;
	}
	
	public Ver_perfil_de_Usuario_comun redirigirVerPerfilUsuario() {
		boolean estaBloqueado = false;
		if (Usuario.user != null) {
			basededatos.Usuario_Registrado[] usuariosMeHanBLoqueado = Usuario.user.meTienenBloqueado.toArray();
			for (int i = 0; i < usuariosMeHanBLoqueado.length; i++) {
				if (Usuario.user.getId_usuario() == usuariosMeHanBLoqueado[i].getId_usuario()) {
					estaBloqueado = true;
					break;
				}
			}
		}
		if (estaBloqueado) {
			return VerperfildeUsuarioquemehaBloqueado();
		} else
			return VerperfildeUsuarioNRREAdmin();
	}
	
	public Ver_perfil_de_Usuario_que_me_ha_Bloqueado VerperfildeUsuarioquemehaBloqueado() {
		this._verperfildeUsuarioquemehaBloqueado = new Ver_perfil_de_Usuario_que_me_ha_Bloqueado(this, this.u);
		return this._verperfildeUsuarioquemehaBloqueado;
	}

	public Ver_perfil_de_Usuario_NR_RE_Admin_comun VerperfildeUsuarioNRREAdmin() {
		this._verperfildeUsuarioNRREAdmin = new Ver_perfil_de_Usuario_NR_RE_Admin(this, this.u);
		return this._verperfildeUsuarioNRREAdmin.redirigirVerPerfilUsuario();
	}
}