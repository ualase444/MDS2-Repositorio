package interfaz;

import vistas.VistaVerperfildeusuariocomun;

public class Ver_perfil_de_Usuario_comun extends VistaVerperfildeusuariocomun{
//	private Image _imageDeFondo;
//	private Image _fotoDePerfil;
//	private Label _nick;
	public Encabezado _encabezado;

	public Ver_perfil_de_Usuario_comun() {
		Encabezado();
	}
	
	public void Encabezado() {
		this._encabezado = new Encabezado(this);
		this.getEncabezadoContent().add(this._encabezado.redirigirEncabezado());
	}
}