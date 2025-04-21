package interfaz;

import com.vaadin.flow.component.Component;

public class Lista_HG_US {
	public Usuario_Registrado _usuarioRegistrado;
	public Lista_de_Hashtags_Inicio_Usuario_Registrado _listadeHashtagsInicioUsuarioRegistrado;
	public Listado_de_Usuarios _listadodeUsuarios;

	public Lista_HG_US(Usuario_Registrado usuarioRegistrado) {
		this._usuarioRegistrado = usuarioRegistrado;
	}
	
	public Component redirigirLista(int numLista) {
		if (numLista == 0) {
			return ListadeHashtagsInicioUsuarioRegistrado();
		} else
			return ListadodeUsuarios();
	}
	
	public Component ListadeHashtagsInicioUsuarioRegistrado() {
		this._listadeHashtagsInicioUsuarioRegistrado = new Lista_de_Hashtags_Inicio_Usuario_Registrado(this);
		return this._listadeHashtagsInicioUsuarioRegistrado;
	}

	public Component ListadodeUsuarios() {
		this._listadodeUsuarios = new Listado_de_Usuarios(this);
		return this._listadodeUsuarios;
	}
}