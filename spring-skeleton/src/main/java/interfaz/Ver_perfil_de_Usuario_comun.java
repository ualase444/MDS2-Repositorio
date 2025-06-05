package interfaz;

import vistas.VistaVerperfildeusuariocomun;

public class Ver_perfil_de_Usuario_comun extends VistaVerperfildeusuariocomun{
//	private Image _imageDeFondo;
//	private Image _fotoDePerfil;
//	private Label _nick;
	public Encabezado _encabezado;

	public diagrama_bd.Usuario_Registrado u;
	public Ver_perfil_de_Usuario_comun(diagrama_bd.Usuario_Registrado u) {
		this.u = u;
		Encabezado();
		this.getImagenDeFondo_IMG().setSrc(this.u.getImagenFondoURL());
		this.getFotoDePerfil_IMG().setSrc(this.u.getFotoPerfilURL());
		this.getNick_LB().setText(u.getNickname());
	}
	
	public void Encabezado() {
		this._encabezado = new Encabezado(this);
		this.getEncabezadoContent().add(this._encabezado.redirigirEncabezado());
	}
}