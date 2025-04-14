package interfaz;

import twitter.MainView.Pantalla;
import twitter.MainView.TipoUsuario;
import vistas.VistaEncabezadoadminregistrado;

public class Encabezado_Admin_Registrado extends VistaEncabezadoadminregistrado{
	public Encabezado _encabezado;
	public Encabezado_Administrador _encabezadoAdministrador;
	public Encabezado_Usuario_Registrado _encabezadoUsuarioRegistrado;

	public Encabezado_Admin_Registrado(Encabezado encabezado) {
		this._encabezado = encabezado;
	}
	
	public Encabezado_comun redirigirEncabezado() {
		if (Pantalla.tipoUsuario == TipoUsuario.REGISTRADO) {
			return EncabezadoUsuarioRegistrado();
		} else {
			return EncabezadoAdministrador();
		}
	}
	
	public Encabezado_comun EncabezadoAdministrador() {
		this._encabezadoAdministrador = new Encabezado_Administrador(this);
		return this._encabezadoAdministrador;
	}

	public Encabezado_comun EncabezadoUsuarioRegistrado() {
		this._encabezadoUsuarioRegistrado = new Encabezado_Usuario_Registrado(this);
		return this._encabezadoUsuarioRegistrado;
	}
}