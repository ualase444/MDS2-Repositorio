package interfaz;

import com.vaadin.flow.component.html.Image;

import vistas.VistaVerperfildeusuariocomun;

public class Ver_perfil_de_Usuario_comun extends VistaVerperfildeusuariocomun{
//	private Image _imageDeFondo;
//	private Image _fotoDePerfil;
//	private Label _nick;
	public Encabezado _encabezado;

	public basededatos.Usuario_Registrado u;
	public Ver_perfil_de_Usuario_comun(basededatos.Usuario_Registrado u) {
		this.u = u;
		Encabezado();
		Image imagenDeFondo = new Image(this.u.getImagenFondoURL(),"Error al cargar imagen");
		imagenDeFondo.setWidth("600px");
		imagenDeFondo.setHeight("150px");
		this.getImagenDeFondo_LY().add(imagenDeFondo);
		Image fotoPerfil = new Image(this.u.getFotoPerfilURL(), "Error al cargar imagen");
		fotoPerfil.setWidth("74x");
		fotoPerfil.setHeight("74px");
		this.getFotoDePerfil_LY().add(fotoPerfil);
		this.getNick_LB().setText(u.getNickname());
	}
	
	public void Encabezado() {
		this._encabezado = new Encabezado(this);
		this.getEncabezadoContent().add(this._encabezado.redirigirEncabezado());
	}
}