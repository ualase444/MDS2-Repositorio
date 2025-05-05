package interfaz;

import vistas.VistaVerperfildeusuariocomun;
import diagrama_bd.Usuario_Autentificado;

public class Ver_perfil_de_Usuario_comun extends VistaVerperfildeusuariocomun{
//	private Image _imageDeFondo;
//	private Image _fotoDePerfil;
//	private Label _nick;
	public Encabezado _encabezado;

	public Usuario_Autentificado u;
	public Ver_perfil_de_Usuario_comun(Usuario_Autentificado u) {
		this.u = u;
		Encabezado();
	}
	
	public void Encabezado() {
		this._encabezado = new Encabezado(this);
		this.getEncabezadoContent().add(this._encabezado.redirigirEncabezado());
	}
}